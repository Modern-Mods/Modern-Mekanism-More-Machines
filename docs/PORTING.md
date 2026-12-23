# PORTING - Modern Mekanism More Machines 26.1.2 -> 26.2

Origen: `Modern-Mekanism-More-Machines` (rama Neo/26.1.2, sin modificar). Trabajo en esta carpeta, rama `Neo/26.2` (sin commits ni push).
`mod_version` 2.0.0 (version de los addons portados a 26.2 y 1.21.1).

## Cambios hechos
- Migrado a la estructura del template ModDevGradle (`C:\Users\SrNadien\.claude\templates\gradle`): `gradlew`, `gradlew.bat` y
  `settings.gradle` copiados tal cual; `build.gradle` con la estructura del template (plugins eclipse/idea/maven-publish/
  `net.neoforged.moddev` 2.0.150, `version = mcversion-mod_version-tag_lanzador`, `base.archivesName = mod_name`, runs
  `client/server/gameTestServer/clientData/serverData`, `replaceProperties`, manifest, publishing). Desviaciones necesarias del
  template (el codigo del mod las exige): plugin `io.freefair.lombok` 9.5.0, `accessTransformers { from(...) }`, el sourceSet
  `outlineTest` + tarea `verifySelectionOutlines`, las exclusiones de Java sin dependencia 26.x (datagen, CraftTweaker, EMI) y
  `artifactId = mod_id` en la publicacion (para que otros addons compilen contra `com.jerry:mekmm`).
- `gradle.properties` renombrado al estilo del template: `mcversion`, `neoversion`, `mod_name` = nombre de archivo
  (`MekanismMoreMachine`), `mod_named` = nombre a mostrar (`neoforge.mods.toml` usa ahora `${mod_named}` en `displayName`).
- Versiones: Minecraft 26.2 (`[26.2,26.3)`), NeoForge 26.2.0.95 (el mismo que usa el port de Modern Mekanism 26.2),
  JEI 30.48.0.244 (Maven oficial BlameJared), Modern Mekanism `26.2-10.8.7` (`mekanism_version=10.8.7`).
- Workflow de GitHub y `jitpack.yml`: rama `Neo/26.2`, tags `26.2-<version>`, `MC="26.2"`.
- Render (26.2 elimina `MultiBufferSource`, `ShapeRenderer`): se usa el shim de Modern Mekanism 26.2
  `mekanism.client.render.lib.MultiBufferSource` (9 clases de render/modelos cambiadas de import). Ademas:
  - `RenderTickHandler`: `ShapeRenderer.renderShape` sustituido por el dibujo directo de las aristas con
    `Shapes.block().forAllEdges(...)` (`addVertex/setColor/setNormal/setLineWidth`).
  - `MachineSelectionOutline`: `addCustomRenderer` ahora recibe `(renderState, collector, poseStack, levelRenderState)`; se graba en un
    `RecordingBufferSource` y se envia con `bufferSource.submit(collector)` (mismo patron que `RenderTickHandler` de Modern Mekanism).

## Dependencias
- Modern Mekanism / Generators: coordenada parametrizada (`modern_mekanism_group`, `modern_mekanism_artifact`,
  `modern_mekanism_version`), por defecto JitPack `com.github.Modern-Mods:Modern-Mekanism:26.2-10.8.7`. Ese tag AUN NO esta
  publicado (Modern Mekanism 26.2 sigue en port en `Modern-Mekanism-26.2`).
- Sin version 26.2 (se dejan las de 26.1.2, solo `compileOnly`): Architectury 20.2.19, FTB Library 26.1.2.12,
  FTB Ultimine 26.1.2.7 (integracion opcional `integration/ultimine`), Mystical Agriculture y Cucumber (CurseMaven, solo datagen
  excluido de la compilacion). Bloqueo: decidir cuando salgan sus versiones 26.2.
- Siguen excluidos: datagen (`com/jerry/datagen`), CraftTweaker y EMI (sin version 26.x).

## Estado de compilacion
- `compileJava` OK contra una copia local de los jars de Modern Mekanism 26.2 (`Modern-Mekanism-26.2/build/libs`, snapshot en curso del
  otro port) colocada en un repo Maven local con la estructura JitPack (`com/github/Modern-Mods/Modern-Mekanism/26.2-10.8.7/`)
  y usando `-Dmaven.repo.local=<ese repo>`. `publishToMavenLocal` OK (`com.jerry:mekmm:26.2-2.0.0-NeoForge`).
- `runClient` NO se ha lanzado: habia un `runClient` de otro agente en marcha (regla: no abrir otro cliente).

## Notas / pendientes
- La rama upstream `mekanism/Mekanism@26.2` NO sirve para compilar el addon: es otra refactorizacion (`mekanism.api.annotations`
  eliminado, capabilities/slots reorganizados) y da ~6000 errores.
- Compilar contra el jar de Modern Mekanism 26.1.2 es imposible en 26.2 (`net.minecraft.advancements.Criterion` ya no existe: javac aborta).
- Cuando Modern Mekanism 26.2 este publicado en JitPack/mavenLocal, comprobar de nuevo `compileJava` y probar `runClient`.
- Si Modern Mekanism cambia la base de render definitiva (hoy es el shim `MultiBufferSource`), habra que reescribir los renderers
  (`createRenderState/extractRenderState/submit`).

## Actualizacion: coordenada de Modern Mekanism 26.2 (sustituye a lo anterior sobre JitPack/stand-ins)
- Modern Mekanism 26.2 ya esta publicado en mavenLocal: `velrondevs.mekanismmodern:Mekanism:10.8.7-neoforge-26.2`
  (`modern_mekanism_group/_artifact/_version` en `gradle.properties`). `build.gradle`: `compileOnly` main + `generators`,
  `runtimeOnly` `all` (clasificador). Comentario en `build.gradle` y `gradle.properties`: **al etiquetar Modern Mekanism 26.2 en JitPack hay que volver a
  la coordenada JitPack `com.github.Modern-Mods:Modern-Mekanism:26.2-10.8.7`** (group `com.github.Modern-Mods`, artifact `Modern-Mekanism`).
- `neoforge.mods.toml`: `logoFile` (obsoleto) -> `bannerFile` (logo 2140x1000). No hay `.png.mcmeta` con `"frames": []`.
- `./gradlew compileJava publishToMavenLocal` normal OK (sin stand-ins). Publica `com.jerry:mekmm:26.2-2.0.0-NeoForge` en mavenLocal para Extras.
- `runClient` NO ejecutado (regla del usuario: no abrir el juego hasta terminar).
- Que verificar en el `runClient` final: que cargue con Modern Mekanism 26.2 + Generators sin excepciones; ver los bloques grandes
  (Large Wind Generator, Solar Heat Generator, Large Pigment Mixer, Large Antiprotonic Nucleosynthesizer, Wireless Transmission Station)
  porque sus renderers pasan por el shim `MultiBufferSource`; el contorno de seleccion de las maquinas grandes (`MachineSelectionOutline`);
  el resaltado de bloques (`RenderTickHandler`, lineas sin profundidad); texturas animadas; que la integracion con FTB Ultimine no se
  cargue (mod ausente); el item de cada bloque en el creativo/JEI; el icono (banner) del mod en la lista de mods.
