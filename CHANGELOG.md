# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [1.0.3] - 2026-12-30

- Added `activateDevice` and `deactivateDevice` helpers for `POST /v1/licenses/activate` and `POST /v1/licenses/deactivate`.

## [1.0.2] - 2026-12-12

- Relicensed public SDK surface under MIT (aligned with sibling public SDKs; replaces Elastic-2.0).
- Pinned OkHttp to 4.12.0 (OkHttp 5.x Maven artifact is metadata-only and breaks compilation).
- CI continues to run on `dev` and `main`.

## [1.0.1] - 2026-10-10

- Relicensed public surface under Elastic License 2.0 (ELv2).
- Raised Maven compiler source/target from Java 11 to Java 17; CI matrix JDK 17 / 21 / 25.
- Added Dependabot for Maven and GitHub Actions.

## [1.0.0] - 2026-04-06

- Initial public SDK surface with repository documentation kit.
