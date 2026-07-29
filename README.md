# Image Viewer

Android app that displays a set of images one at a time, with Previous/Next navigation, a page counter, and a dot indicator. Built for COMP1786 Exercise 2.

## Features

- Displays 5 images loaded from drawable resources.
- `Previous` / `Next` buttons to move between images.
- Page counter in `x / 5` format.
- Dot pagination indicator (active dot highlighted in coral red).
- `Previous` is disabled on the first image, `Next` is disabled on the last image — no crashes at either end.

## Tech stack

- Java, Android XML Views (no Jetpack Compose)
- `Theme.AppCompat.Light.NoActionBar`
- minSdk 24, targetSdk / compileSdk 34

## Project structure

```
app/src/main/
├── java/com/example/image_viewer/
│   └── MainActivity.java      # Navigation logic and UI state
└── res/
    ├── layout/activity_main.xml
    ├── drawable/               # image_01–05, buttons, dot indicator
    └── values/                 # colors, strings, dimens, themes
```

## How it works

`MainActivity` holds an `images[]` array of drawable resource IDs and a `currentIndex`.

| Method | Purpose |
|---|---|
| `showImage()` | Renders the current image and refreshes counter, dots, and buttons |
| `nextImage()` | Moves forward one image, if not on the last one |
| `previousImage()` | Moves back one image, if not on the first one |
| `updateButtonState()` | Enables/disables Previous and Next at the array bounds |
| `updateIndicator()` | Updates the `x / 5` text and the active dot |

## Build & run

```bash
./gradlew assembleDebug
```

Or open the project in Android Studio and run on an emulator/device (API 24+).
