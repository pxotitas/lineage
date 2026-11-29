package lineage.px.command;

import arcana.px.util.Text;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.argument.ArgumentTypes;
import io.papermc.paper.command.brigadier.argument.resolvers.selector.PlayerSelectorArgumentResolver;
import lineage.px.Lineage;
import lineage.px.data.Profile;
import lineage.px.data.Progression;
import lineage.px.menu.ClassSelectMenu;
import lineage.px.menu.ProfileMenu;
import lineage.px.menu.SkillTreeMenu;
import lineage.px.locale.LanguageService;
import lineage.px.origin.OriginClass;
import lineage.px.origins.Classes;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Optional;

public final class ClassCommand {
    private final Lineage lineage;
    private final LanguageService language;

    public ClassCommand(Lineage lineage, LanguageService language) {
        this.lineage = lineage;
        this.language = language;
    }

    public void register(Commands commands) {
        commands.register(Commands.literal("class").executes(context -> openClass(context.getSource())).build(),
                "Opens your lineage.", List.of("classes"));
        commands.register(Commands.literal("lineage").executes(context -> openClass(context.getSource()))
                        .then(Commands.literal("lang").then(Commands.argument("language", StringArgumentType.word())
                                .suggests((context, builder) -> {
                                    List.of("en", "ptbr", "es").stream()
                                            .filter(value -> value.startsWith(builder.getRemainingLowerCase()))
                                            .forEach(builder::suggest);
                                    return builder.buildFuture();
                                }).executes(this::setLanguage)))
                        .build(), "Opens your lineage and language settings.");
        commands.register(Commands.literal("class-ptbr").executes(context -> localizedClass(context.getSource(), LanguageService.PT)).build(),
                "Opens your lineage in Brazilian Portuguese.", List.of("classes-ptbr", "lineage-ptbr"));
        commands.register(Commands.literal("class-es").executes(context -> localizedClass(context.getSource(), LanguageService.ES)).build(),
                "Opens your lineage in Spanish.", List.of("classes-es", "lineage-es"));
        commands.register(Commands.literal("skills").executes(context -> openSkills(context.getSource())).build(),
                "Opens your skill tree.", List.of("skilltree"));
        commands.register(Commands.literal("skills-ptbr").executes(context -> localizedSkills(context.getSource(), LanguageService.PT)).build(),
                "Opens your skill tree in Brazilian Portuguese.", List.of("skilltree-ptbr"));
        commands.register(Commands.literal("skills-es").executes(context -> localizedSkills(context.getSource(), LanguageService.ES)).build(),
                "Opens your skill tree in Spanish.", List.of("skilltree-es"));
        commands.register(admin().build(), "Lineage admin tools.");
    }

    private int localizedClass(CommandSourceStack source, String locale) {
        if (!(source.getSender() instanceof Player player)) return 0;
        language.setLanguage(player, locale);
        return openClass(source);
    }

    private int localizedSkills(CommandSourceStack source, String locale) {
        if (!(source.getSender() instanceof Player player)) return 0;
        language.setLanguage(player, locale);
        return openSkills(source);
    }

    private int setLanguage(CommandContext<CommandSourceStack> context) {
        if (!(context.getSource().getSender() instanceof Player player)) return 0;
        String requested = StringArgumentType.getString(context, "language").toLowerCase(java.util.Locale.ROOT);
        String locale = switch (requested) {
            case "pt", "ptbr", "pt-br", "pt_br" -> LanguageService.PT;
            case "es", "es-es", "es_es" -> LanguageService.ES;
            case "en", "en-us", "en_us" -> LanguageService.EN;
            default -> null;
        };
        if (locale == null) {
            player.sendMessage(Text.error(language.text(player, "messages.language_invalid", "Available languages: en, ptbr, es.")));
            return 0;
        }
        language.setLanguage(player, locale);
        player.sendMessage(Text.info(language.text(player, "messages.language_changed", "Language changed to {language}.",
                java.util.Map.of("language", locale))));
        return 1;
    }

    private LiteralArgumentBuilder<CommandSourceStack> admin() {
        return Commands.literal("lineageadmin")
                .requires(source -> source.getSender().hasPermission("lineage.admin"))
                .then(Commands.literal("set").then(Commands.argument("player", ArgumentTypes.player())
                        .then(Commands.argument("class", StringArgumentType.word())
                                .suggests((context, builder) -> {
                                    Classes.all().stream().map(OriginClass::id)
                                            .filter(id -> id.startsWith(builder.getRemainingLowerCase()))
                                            .forEach(builder::suggest);
                                    return builder.buildFuture();
                                })
                                .executes(this::set))))
                .then(Commands.literal("reset").then(Commands.argument("player", ArgumentTypes.player())
                        .executes(context -> {
                            Player target = target(context);
                            lineage.clear(target);
                            context.getSource().getSender().sendMessage(Text.info("Reset " + target.getName() + "'s lineage."));
                            new ClassSelectMenu(lineage, target).open(target);
                            return 1;
                        })))
                .then(Commands.literal("rebirth").then(Commands.argument("player", ArgumentTypes.player())
                        .executes(context -> {
                            Player target = target(context);
                            target.getInventory().addItem(lineage.rebirth().create()).values()
                                    .forEach(left -> target.getWorld().dropItem(target.getLocation(), left));
                            context.getSource().getSender().sendMessage(Text.info("Gave a Rebirth Star to " + target.getName() + "."));
                            return 1;
                        })))
                .then(Commands.literal("xp").then(Commands.argument("player", ArgumentTypes.player())
                        .then(Commands.argument("amount", IntegerArgumentType.integer(1))
                                .executes(context -> {
                                    Player target = target(context);
                                    Progression.grant(target, IntegerArgumentType.getInteger(context, "amount"));
                                    context.getSource().getSender().sendMessage(Text.info("Gave lineage XP to " + target.getName() + "."));
                                    return 1;
                                }))))
                .then(Commands.literal("reload").executes(context -> {
                    int count = lineage.reload();
                    context.getSource().getSender().sendMessage(Text.info("Reloaded " + count + " lineages."));
                    return 1;
                }))
                .then(Commands.literal("level").then(Commands.argument("player", ArgumentTypes.player())
                        .then(Commands.argument("level", IntegerArgumentType.integer(1, Profile.MAX_LEVEL))
                                .executes(context -> {
                                    Player target = target(context);
                                    Profile profile = Profile.of(target);
                                    profile.level(IntegerArgumentType.getInteger(context, "level"));
                                    profile.xp(0);
                                    lineage.classOf(target).ifPresent(origin -> origin.refresh(target));
                                    context.getSource().getSender().sendMessage(Text.info("Set " + target.getName() + " to level " + profile.level() + "."));
                                    return 1;
                                }))))
                .then(Commands.literal("respec").then(Commands.argument("player", ArgumentTypes.player())
                        .executes(context -> {
                            Player target = target(context);
                            Profile.of(target).clearRanks();
                            lineage.classOf(target).ifPresent(origin -> origin.refresh(target));
                            context.getSource().getSender().sendMessage(Text.info("Refunded " + target.getName() + "'s skill points."));
                            return 1;
                        })))
                .then(Commands.literal("cooldowns").then(Commands.argument("player", ArgumentTypes.player())
                        .executes(context -> {
                            Player target = target(context);
                            lineage.classOf(target).ifPresent(origin -> origin.resetCooldowns(target));
                            context.getSource().getSender().sendMessage(Text.info("Cleared " + target.getName() + "'s cooldowns."));
                            return 1;
                        })))
                .then(Commands.literal("relocate").then(Commands.argument("class", StringArgumentType.word())
                        .executes(context -> {
                            Optional<OriginClass> origin = Classes.find(StringArgumentType.getString(context, "class"));
                            if (origin.isEmpty()) {
                                context.getSource().getSender().sendMessage(Text.error("Unknown class."));
                                return 0;
                            }
                            var sender = context.getSource().getSender();
                            lineage.homelands().forget(origin.get());
                            sender.sendMessage(Text.info("Looking for a new homeland for " + origin.get().name() + "..."));
                            lineage.homelands().find(origin.get()).thenAccept(home -> sender.sendMessage(Text.info(
                                    "Homeland for " + origin.get().name() + ": " + home.getBlockX() + ", "
                                            + home.getBlockY() + ", " + home.getBlockZ() + ".")));
                            return 1;
                        })));
    }

    private int set(CommandContext<CommandSourceStack> context) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        Player target = target(context);
        Optional<OriginClass> origin = Classes.find(StringArgumentType.getString(context, "class"));
        if (origin.isEmpty()) {
            context.getSource().getSender().sendMessage(Text.error("Unknown class."));
            return 0;
        }
        lineage.change(target, origin.get());
        context.getSource().getSender().sendMessage(Text.info(target.getName() + " is now a " + origin.get().name() + "."));
        return 1;
    }

    private static Player target(CommandContext<CommandSourceStack> context) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        return context.getArgument("player", PlayerSelectorArgumentResolver.class).resolve(context.getSource()).getFirst();
    }

    private int openClass(CommandSourceStack source) {
        if (!(source.getSender() instanceof Player player)) {
            return 0;
        }
        Optional<OriginClass> origin = lineage.classOf(player);
        if (origin.isPresent()) {
            new ProfileMenu(lineage, origin.get(), player).open(player);
        } else {
            new ClassSelectMenu(lineage, player).open(player);
        }
        return 1;
    }

    private int openSkills(CommandSourceStack source) {
        if (!(source.getSender() instanceof Player player)) {
            return 0;
        }
        Optional<OriginClass> origin = lineage.classOf(player);
        if (origin.isEmpty()) {
            player.sendMessage(Text.error(language.text(player, "messages.choose_lineage", "Choose a lineage first with /class.")));
            return 0;
        }
        if (Profile.of(player).hasClass()) {
            new SkillTreeMenu(lineage, origin.get(), player).open(player);
        }
        return 1;
    }
}
