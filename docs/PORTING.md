# Port a 1.21.1 (NeoForge 21.1.250) - Modern Mekanism: MoreMachine

Origen: `Modern-Mekanism-More-Machines` (26.1.2). Esta carpeta no modifica el origen.

## Que se hizo
- Base de codigo: la rama upstream 1.21.1 de lostmyself8 (los cambios de Modern en 26.1.2 son solo de metadatos/marca), con `src/main/templates` movido a `src/main/resources/META-INF` y el `neoforge.mods.toml` de Modern (displayName `${mod_named}`, dependencia opcional de `evolvedmekanism`).
- Migrado a ModDevGradle con los templates de `.claude/templates/gradle` (build.gradle, gradle.properties, gradlew, gradlew.bat, settings.gradle). Despues solo se tocaron dependencias y variables. Se anaden el plugin `io.freefair.lombok` y la tarea `verifySelectionOutlines` (ya existian en el original).
- `gradle.properties`: Minecraft 1.21.1, NeoForge 21.1.250, Parchment 1.21.1 (2024.11.17). `mod_version` 2.0.0 (version de los addons portados a 26.2 y 1.21.1).
- Dependencia de Modern Mekanism 1.21.1: `velrondevs.mekanismmodern:Mekanism:10.8.7-neoforge-1.21.1` (mavenLocal, publicada por el port de Modern Mekanism 1.21.1; basado en Mekanism 10.7.20). Cuando exista el tag en JitPack la coordenada pasa a `com.github.Modern-Mods:Modern-Mekanism:10.8.7-neoforge-1.21.1` (variable `modern_mekanism_dep`).
- Cambio de API por Mekanism 10.7.20: `setCanTankEject(...)` pasa a `setCanChemicalTankEject((tipo, tank) -> ...)` (y `setCanFluidTankEject` en Liquifying Factory y Fluid Replicator). 12 sitios.
- Dependencias: Maven oficial (JEI/CRT en BlameJared, EMI en Terraformers, FTB, Architectury, CC:Tweaked) y CurseMaven para Jade, Cucumber, Mystical Agriculture, Immersive Engineering, Evolved Mekanism, Mekanism Covers e Iglee Library (runtime, la exige Evolved Mekanism). Nada de Modrinth.
- CI: workflow en rama `Neo/1.21.1`, Java 21, tag `1.21.1-<version>`; `jitpack.yml` con `openjdk21`.
- Publicado a mavenLocal como `com.jerry:Modern-Mekanism-More-Machines-1.21.1:1.21.1-2.0.0-NeoForge` para que lo use Extras (volver a ejecutar `publishToMavenLocal` tras cambios de codigo).

## Comprobaciones
- `./gradlew compileJava` y `outlineTestClasses`: BUILD SUCCESSFUL (contra Modern Mekanism 1.21.1).
- `./gradlew runClient`: el juego arranca con Modern Mekanism 10.8.7, Evolved Mekanism y MoreMachine 2.0.0 cargados, sin errores fatales ni de mixin. Solo hay avisos de modelos de otros mods (Immersive Engineering, Evolved Mekanism) y un `minecraft:block_block` ausente en el modelo `mekmm:block/factory/centrifuging/base`.

## Pendiente
- Probar en un mundo las maquinas, las factories y los compats (no se hicieron pruebas en mundo ni servidor).
- Revisar el aviso del modelo `centrifuging/base` (referencia a `minecraft:block_block`).
- Etiquetar el tag de JitPack y cambiar `modern_mekanism_dep` cuando Modern Mekanism 1.21.1 este publicado.
- README/CURSEFORGE no se tocan (mencionan versiones historicas).

## Bloqueos
- Ninguno.
