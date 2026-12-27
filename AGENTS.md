# qbit-web-performance

Level: Installed by others

## Before editing

Read [README.md](README.md) for setup and conventions on this branch.

## Where to work

Start in `src/`. Check dependencies and build plugins in `pom.xml`.
Use `checkstyle/` for style rules.
Check downstream compatibility before changing a public interface or a managed dependency.

## Checks

Run `./mvnw verify` from the Maven project root.
Run `git diff --check` and report failed or skipped checks, including any missing prerequisites.

## Differences

Use the Maven wrapper in this branch so local Maven upgrades cannot change the build.
