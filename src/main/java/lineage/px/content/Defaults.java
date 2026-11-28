package lineage.px.content;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Writer;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Properties;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public final class Defaults {
    private static final String MANIFEST = ".defaults";

    private Defaults() {
    }

    // Copies the jar's defaults/<folder>/ into target. A file the server owner never touched is
    // replaced when the jar ships a newer version; an edited file is left alone.
    public static int export(Class<?> owner, String folder, Path target) throws IOException {
        Path jar;
        try {
            jar = Path.of(owner.getProtectionDomain().getCodeSource().getLocation().toURI());
        } catch (URISyntaxException e) {
            throw new IOException(e);
        }
        Files.createDirectories(target);
        Path manifestFile = target.resolve(MANIFEST);
        Properties manifest = new Properties();
        if (Files.exists(manifestFile)) {
            try (Reader reader = Files.newBufferedReader(manifestFile)) {
                manifest.load(reader);
            }
        }
        String prefix = "defaults/" + folder + "/";
        int written = 0;
        try (JarFile file = new JarFile(jar.toFile())) {
            for (JarEntry entry : file.stream().toList()) {
                if (entry.isDirectory() || !entry.getName().startsWith(prefix)) {
                    continue;
                }
                String relative = entry.getName().substring(prefix.length());
                byte[] bytes;
                try (InputStream in = file.getInputStream(entry)) {
                    bytes = in.readAllBytes();
                }
                String shipped = hash(bytes);
                Path out = target.resolve(relative);
                if (Files.exists(out)) {
                    String current = hash(Files.readAllBytes(out));
                    if (current.equals(shipped) || !current.equals(manifest.getProperty(relative))) {
                        manifest.setProperty(relative, current.equals(shipped) ? shipped : manifest.getProperty(relative, ""));
                        continue;
                    }
                }
                Files.createDirectories(out.getParent());
                Files.write(out, bytes);
                manifest.setProperty(relative, shipped);
                written++;
            }
        }
        try (Writer writer = Files.newBufferedWriter(manifestFile)) {
            manifest.store(writer, "Hashes of the default files. Delete a line to stop updates of that file.");
        }
        return written;
    }

    private static String hash(byte[] bytes) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
