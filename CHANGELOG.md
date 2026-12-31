# Changelog

All notable changes to PekRadar will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [0.1.1] - 2026-12-31
### Added
- **Sun and Moon:** The new module `core:sky` knows where the Sun and the Moon are, for every place and time. Its answers are at most 0.1 degrees away from those of NASA's JPL. No screen uses it yet.
- **Astronomy Engine:** The code of this open source library is in `third-party/astronomy`, because it can't be downloaded like the other libraries.

## [0.1.0] - 2026-12-31
### Added
- **First App:** PekRadar can be built and opened. It shows its name and has the duck with a "PekRadar" sign as its icon, but no sky events yet.
- **Shared Code:** The build, the design and the test tools come from `pek-platform`, the same as in the other Pek apps.
- **Checks:** Every pull request is checked on GitHub: code format, detekt, lint, all tests with their coverage, the debug and the release build. Dependabot suggests updates once a week.
