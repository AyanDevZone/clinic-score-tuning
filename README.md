# clinic-score-tuning

![Kotlin](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![license](https://img.shields.io/badge/license-MIT-green)

## What's new

**0.1.0** — first cut

- Pairwise comparison across a batch
- FAR and FRR for every threshold
- Equal-error and strict-FAR suggestions
- Maths is unit tested without a phone

**Unreleased** — planned

- CSV export of the sweep
- Plot FAR/FRR curves
- Separate runs per lighting condition
- Pick the threshold for a target FAR automatically

## About

Helps you pick a match threshold for the patients from your own photos instead of guessing. Reception captures a patient's face and the record opens on a match instead of a name search.

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

## Getting started

1. Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
2. Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
3. Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
4. Plug in an arm64 phone and run the `app` configuration.
5. Select a folder's worth of photos named `person_1.jpg`, `person_2.jpg`... and read the table.

## Links

Related: [idv-agent](https://github.com/faceonlive/idv-agent) runs ID document reading, liveness and 1:1 matching end to end if you want more than the on-device check.
