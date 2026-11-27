# Primeiros passos

## Requisitos

- Paper 26.3
- Java 25
- [Arcana](https://github.com/pxotitas/arcana) 1.0.0 ou mais novo

## Instalação

1. Coloque o `arcana-1.0.0.jar` e o `lineage-1.0.0.jar` na pasta `plugins` do servidor.
2. Reinicie o servidor.
3. Alguns segundos depois de ligar, o Lineage começa a procurar a terra natal de cada linhagem, uma de cada vez. O console registra cada uma, por exemplo `[Lineage] Homeland for Samurai set at -1982, 101, 610.` Isso só acontece uma vez por mundo; os lugares ficam salvos em `plugins/Lineage/homelands.yml`.

## Configuração

`plugins/Lineage/config.yml`:

```yaml
# Optional head textures for the class icons in /class.
icons: {}

# How far from world spawn to look for each homeland, in blocks.
search-radius: 6400
```

Pra usar uma cabeça personalizada como ícone de uma linhagem, adicione o id da textura de uma URL `textures.minecraft.net/texture/<id>`:

```yaml
icons:
  samurai: 7f3c2a...
```

## Build

O Lineage compila junto com o Arcana num composite build do Gradle, então clone os dois lado a lado:

```
git clone https://github.com/pxotitas/arcana
git clone https://github.com/pxotitas/lineage
cd lineage
./gradlew build
```

O jar fica em `build/libs`.
