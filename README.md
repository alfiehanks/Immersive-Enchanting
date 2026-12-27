<p align="center">
  <img src="src/main/resources/immersiveenchanting.png" alt="Immersive Enchanting logo" width="160">
</p>

<h1 align="center">Immersive Enchanting</h1>

<p align="center">
  Immersive Enchanting reimagines and reworks the vanilla enchanting experience. Choose your enchantments through a new skill-tree based enchanting GUI! Use materials instead of levels to enchant.
</p>

---

## About

Immersive Enchanting replaces the random enchanting table with one where you decide what you get.

- **Find Ancient Books.** They're hidden throughout the world, each holding the knowledge of one enchantment.
- **Fill your Chiseled Bookshelves.** Place Chiseled Bookshelves around an enchanting table in the same arrangement as vanilla bookshelves, then put your Ancient Books in them.
- **Choose and craft.** Every enchantment your books unlock appears in the enchanting table. Hover over one to see what it needs (materials, fuel and levels), then craft it onto your item.
- **Work with your books.** Replicate an Ancient Book to make a copy, or transmute it into a different enchantment. Enchantments can also be removed from items.

Almost everything can be configured, from how far the table searches for bookshelves to whether vanilla enchanted books still appear in loot and villager trades.

### Supported versions

| Minecraft | Loader   |
|-----------|----------|
| 1.20.1    | Forge    |
| 1.21.1    | NeoForge |
| 26.1      | NeoForge |
| 26.1.2    | NeoForge |

Immersive Enchanting requires [AlfinoLib](https://github.com/alfiehanks/AlfinoLib).

### Works with

- **JEI**: shows what each enchantment costs.
- **Enchantment Descriptions**: adds descriptions to Ancient Books and the enchanting table.
- **Ponder** (1.20.1 and 1.21.1): an animated guide to the enchanting table.
- **Enchant Limiter** (1.21.1): the table respects its enchantment limits.

### For modpack developers

Enchantment costs, enchanting fuels and more are set with datapacks, so you can balance Immersive Enchanting for your pack and add costs for other mods' enchantments. See the [wiki](https://github.com/alfiehanks/Immersive-Enchanting/wiki) for how.

### Bugs and suggestions

Please report them on the [issue tracker](https://github.com/alfiehanks/Immersive-Enchanting/issues).

---

## Contributing

Contributions are welcome. **Pull requests must work on every supported version.** Immersive Enchanting is developed for all versions at once, from one codebase, so a change that only works on one version can't be merged. Before opening a pull request, check that every version builds (`./gradlew build`) and that your change works in game on each one.

### Requirements

- A **JDK 25** to run Gradle. A JRE isn't enough. In IntelliJ, set it under *Settings > Build, Execution, Deployment > Build Tools > Gradle > Gradle JVM*. Each version still builds and runs with its own Java version (17, 21 or 25), which Gradle downloads by itself.
- **IntelliJ IDEA** is recommended, with the [Stonecutter](https://stonecutter.kikugie.dev/) IntelliJ plugin, which helps with version comments (see below).

### Project structure

```
src/main/                   Code and resources shared by every version
versions/<version>/         One folder per version, e.g. versions/1.21.1-neoforge
    gradle.properties         Loader and dependency versions for that version
    src/main/resources/       Resources that differ between versions (mods.toml, mixin configs, some data)
    src/main/templates/       A mods.toml template, if the version needs its own
    run/                      That version's game folder for dev runs
build.gradle                The build for every version. Libraries and compat mods are listed at the top.
settings.gradle             The list of versions
stonecutter.gradle          The active version
gradle.properties           Mod properties shared by every version
```

Nearly all code lives in `src/main/java`, shared by every version. Where versions differ, the differences are written next to each other in the same file using Stonecutter.

### Stonecutter

The project uses [Stonecutter](https://stonecutter.kikugie.dev/) to build every version from the same source. Read its documentation if you're new to it.

**The active version.** Only one version is "active" at a time. Its code is uncommented in `src/`, while code for the other versions is commented out. The active version is set in `stonecutter.gradle`. Switch it with the Gradle tasks in the *stonecutter* group, such as *Set active project to 26.1.2-neoforge*, or with the IntelliJ plugin. Work in the version you're testing, then run `./gradlew compileJava` to check every version still compiles.

**Writing version differences.** Wrap the code that differs in Stonecutter comments, with a condition on the Minecraft version:

```java
//? if >=26.1 {
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
//?} elif 1.21.1 {
/*import net.neoforged.neoforge.event.AddReloadListenerEvent;
*///?} else {
/*import net.minecraftforge.event.AddReloadListenerEvent;
*///?}
```

Conditions compare the Minecraft version: `1.21.1`, `>=26.1`, `<26.1`, and combinations such as `<26.1 || >=26.1.2`. Write the code for the active version. Stonecutter comments the other branches out, and uncomments them when you switch.

A few rules:

- **Blocks can't be nested**, as Java comments don't nest. Use a flat `if` / `elif` / `else` chain, or several blocks one after another.
- **Don't wrap a block around comments only**, such as a javadoc for one version. Stonecutter can't tell those apart from disabled code. Put the comment inside the block with the code it belongs to.
- **Keep the differences small.** If something differs between versions and could be useful elsewhere, add it to [AlfinoLib](https://github.com/alfiehanks/AlfinoLib) instead, so Immersive Enchanting can call one method on every version.

**Before committing, switch back to the standard version, 1.21.1-neoforge.** Run the *Reset active project* task, which switches to it, and check `stonecutter.gradle` says `stonecutter.active '1.21.1-neoforge'`. Every version comment flips when the active version changes, so committing from another version would add needless changes all over the codebase.

### Running the game

IntelliJ run configurations are created for you on every Gradle sync, in a folder for each version:

| Run | What it loads |
|-----|---------------|
| Client (Main) | Immersive Enchanting, AlfinoLib and its required libraries |
| Client (Compat) | The same, plus every mod Immersive Enchanting has compatibility code for |
| Server (Main) | A dedicated server, as Client (Main) |
| Server (Compat) | A dedicated server, as Client (Compat) |

The Main runs show how the mod behaves alone. The Compat runs are for testing the integrations with JEI, Enchantment Descriptions and the others. The compat mods are listed per version in `compatMods` at the top of `build.gradle`. They're compiled against on every run, but only loaded in the Compat runs.

The runs start Gradle tasks, such as `:1.21.1-neoforge:runDevClient`, so each version runs with its own Java version. Debugging works as normal. Only missing run configurations are created, so your changes to them are kept. To reset one, delete its file in `.run/` and sync Gradle again. Each version's game folder is `versions/<version>/run`.

### AlfinoLib

Immersive Enchanting is built on [AlfinoLib](https://github.com/alfiehanks/AlfinoLib), a library that gives the same API on every Minecraft version and loader (GUI, networking, datapacks, registries and more). Its documentation is on the [AlfinoLib wiki](https://github.com/alfiehanks/AlfinoLib/wiki).

To work on both at once, publish AlfinoLib locally with `./gradlew publishToMavenLocal` in AlfinoLib, then set `alfinolib_local=true` in Immersive Enchanting's `gradle.properties`. With it set to `false`, the AlfinoLib release on CurseForge is used instead.

### Adding a version

1. Add it to `settings.gradle`, e.g. `version '1.21.4-neoforge', '1.21.4'`.
2. Create `versions/<version>/gradle.properties`, using another version's as a starting point.
3. Add any resources or a `mods.toml` template that differ for it under `versions/<version>/src/main`.
4. Add its libraries and compat mods at the top of `build.gradle`.
5. Make it the active version, fix what doesn't compile with version comments, and check every other version still compiles.

---

## License

Immersive Enchanting is licensed under the [GNU General Public License v3.0](https://choosealicense.com/licenses/gpl-3.0/).
