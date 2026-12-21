<!-- PROJECT SHIELDS -->
[![Modrinth Downloads](https://img.shields.io/modrinth/dt/A43QxcmP?logo=modrinth&label=Modrinth)](https://modrinth.com/project/A43QxcmP) [![Modrinth Version](https://img.shields.io/modrinth/v/A43QxcmP?label=Version)](https://modrinth.com/project/A43QxcmP/versions) [![Latest Tag](https://img.shields.io/github/v/tag/CuddlesPrime/Liquid-Milk-Mod?sort=semver&label=Tag)](https://github.com/CuddlesPrime/Liquid-Milk-Mod/tags)

<!-- PROJECT LOGO -->
<br/>
<div align="center">
  <a href="https://github.com/CuddlesPrime/Liquid-Milk-Mod">
    <img src="logo.png" alt="Logo" width="100" height="100">
  </a>
  <h3 align="center">
    Liquid Milk
  </h3>
</div>

<!-- TABLE OF CONTENTS -->
<details>
  <summary><b>Table of Contents</b></summary>
  <ol>
    <li>
      <a href="#about-the-project">About The Project</a>
      <ul>
        <li><a href="#built-with">Built With</a></li>
      </ul>
    </li>
    <li>
      <a href="#getting-started">Getting Started</a>
      <ul>
        <li><a href="#build">Build</a></li>
        <li><a href="#run">Run</a></li>
      </ul>
    </li>
    <li><a href="#license">License</a></li>
  </ol>
</details>

## About The Project

Makes milk a real, placeable fluid. Pour it from a bucket like water, or let modded pipes and pumps spill it into the world.

A NeoForge mod for Minecraft 1.21.1

NeoForge already has a milk fluid that other mods can pipe, pump and store in tanks, but it has no block, so it can't exist in the world. [Liquid Milk](https://modrinth.com/mod/liquid-milk) fixes this by giving the NeoForge milk a placeable block in the world.

Unlike other mods with similar functionality, this mod does not create it's own liquid and instead relies on NeoForge's own liquid. This allows mods like [Create](https://modrinth.com/mod/create) to be completly compatible by default and place milk in the world the same as they would any other liquid.

Alongside mod compatibilies, this mod allows the player to now place milk in the world with a bucket. The bucket is still drinkable if not looking at placeable block.

### Built With

- [Gradle](https://gradle.org/)
- [Java 21](https://openjdk.org/projects/jdk/21/)
- [NeoForge](https://neoforged.net/)
- [Parchment](https://parchmentmc.org/)

## Getting Started

Use any JDK 21.

### Build

```sh
./gradlew build
```

The mod jar is written to `build/libs/liquidmilk-<version>.jar`.

### Run

```sh
./gradlew runClient   # a Minecraft client with the mod loaded
./gradlew runServer   # a dedicated server (run/ holds its world and eula.txt)
```


## License

Distributed under the MIT License. See [LICENSE.txt](LICENSE.txt) for more information. The Gradle build files come from the [NeoForge MDK](https://github.com/NeoForged/MDK) (MIT, see [TEMPLATE_LICENSE.txt](TEMPLATE_LICENSE.txt)).
