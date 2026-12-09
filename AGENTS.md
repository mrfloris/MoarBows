# MoarBows

- Work here; keep upstream authorship/history and notices. Upstream starting commit is `38747cf1b731136d5faadba0946638edf206dd8d` from Indyuce/moar-bows.
- Public testing fork: https://github.com/mrfloris/MoarBows. Keep `origin` and `upstream` HTTPS. No upstream LICENSE file was supplied; do not invent a license.
- Run `./mvnw -B -ntp clean verify` with installed Oracle JDK 25 for Maven and compilation and Oracle JDK 27 for tests and smoke servers. Discover both dynamically on macOS or set `MOARBOWS_BUILD_JAVA_HOME` and `MOARBOWS_TEST_JAVA_HOME` to explicit installed homes. Validate the Oracle vendor and major versions and compile all plugin/probe/test sources to Java 25 bytecode.
- The 26.4 prerelease JAR compiles against `26.4.build.53-alpha` and declares Paper 26.2 as its minimum API. Keep the pinned 26.2 and 26.3 checks for regression coverage. Use `.scratch/runtime/Paper-26.4/` for the current alpha smoke server.
- Start Paper discovery at https://docs.papermc.io/llms.txt and verify exact APIs at https://jd.papermc.io/paper/26.4/ (or the matching older version). Never vendor llms-full.txt.
- No NMS or reflective CraftBukkit probes. Keep blocking configuration/network/file I/O asynchronous and world/player/inventory mutations on the server thread.
- Preserve all 28 built-in bows and optional WorldGuard integration. Honor cancellation and permission/protection checks; one accepted native shot pays native ammo/durability once. Extra projectiles must not create pickup ammunition.
- Identity is `moarbows:moarbow` plus `moarbows:moarbowlevel` PDC. Names/lore are presentation. Legacy untagged migration requires explicit admin selection and preserves unrelated metadata.
- GUI actions must validate the current holder/session, owner, permissions and free space. Refuse malformed identities, conflicting anvil inputs and stale actions.
- Tests live in `src/test`; the separate real-server probe lives in `src/smoke` and must never enter the distributable JAR. See `docs/TESTING.md` and `scripts/smoke-test.py`.
- Test servers, worlds, binaries, caches, logs and downloaded dependencies stay under ignored `.scratch/`. Never deploy to live servers or alter other projects. AncientGates contributed only copies of its cached Paper binaries/libraries.
- Before release, run a clean Oracle JDK 25 build, the Oracle JDK 27 regression suite and each pinned isolated runtime with restart. Review the diff, document untested gameplay and integrations, and publish the JAR as a GitHub prerelease asset.
