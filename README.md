# Bikini Bottom

Adds SpongeBob, Patrick and Squidward as mobs you can spawn with eggs. Fan-made; not affiliated with Nickelodeon.

- **Minecraft:** 1.21.8
- **Loader:** Fabric
- **Mod id:** `spongebob`

## Building

```bash
./gradlew build
```

The jar lands in `build/libs/`.

## Releasing

Push a tag (`v1.0.0`). The workflow in `.github/workflows/release.yml` builds it
and uploads to Modrinth. Set `MODRINTH_PROJECT_ID` as a repo variable first, or
the run goes green and publishes nothing.
