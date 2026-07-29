# BUILD SPEC — COMP1786 Exercise 2: Image Viewer App

## Objective

Build an Android Image Viewer application for COMP1786 coursework.

**Priority:**
1. Coursework requirements
2. Correct Android implementation
3. UI consistency with Exercise 1 Calculator App

---

## Project Configuration

| Setting     | Value                              |
|-------------|-------------------------------------|
| Application | Image Viewer                        |
| Language    | Java                                 |
| UI          | XML Views only (no Jetpack Compose) |
| Theme       | `Theme.AppCompat.Light.NoActionBar` |
| minSdk      | 24                                   |
| compileSdk  | 34                                   |
| targetSdk   | 34                                   |

---

## Coursework Requirements

The application must:

- Display one image at a time.
- Load images from Android drawable resources.
- Allow users to move between images using **Previous** and **Next** buttons.

The application contains **5 images**.

---

## Image Resources

**Location:** `app/src/main/res/drawable/`

**Files:**
- `image_01.jpg`
- `image_02.jpg`
- `image_03.jpg`
- `image_04.jpg`
- `image_05.jpg`

---

## User Interface Design

The design must be consistent with the Exercise 1 Calculator App.

**Style:**
- White background
- Black text
- Coral red accent colour
- Rounded components
- Modern Android style
- Clean spacing

---

## Main Screen Layout

The screen contains:

### 1. App Title
Text: `Image Viewer`

### 2. Image Display Area
Component: `ImageView`

Requirements:
- Large, centered image.
- Rounded corners.
- Maintain image aspect ratio.

### 3. Image Counter
Format: `1 / 5`

Examples: `2 / 5`, `3 / 5`, `4 / 5`, `5 / 5`

### 4. Pagination Indicator

Display five dots.

Example (Image 3): `○ ○ ● ○ ○`

Rules:
- Current image → coral red dot
- Other images → light grey dots

### 5. Navigation Buttons

Two buttons: **Previous** and **Next**

---

## Button States

| State         | Counter | Previous | Next     |
|---------------|---------|----------|----------|
| First image   | `1 / 5` | Disabled | Enabled  |
| Middle images | `3 / 5` | Enabled  | Enabled  |
| Last image    | `5 / 5` | Enabled  | Disabled |

> The app must not crash at the first or last image.

---

## Android Project Structure

```
app/src/main/
├── java/com/example/imageviewerapp/
│   └── MainActivity.java
└── res/
    ├── layout/
    │   └── activity_main.xml
    ├── drawable/
    │   ├── image_01.jpg
    │   ├── image_02.jpg
    │   ├── image_03.jpg
    │   ├── image_04.jpg
    │   ├── image_05.jpg
    │   ├── bg_button_red.xml
    │   ├── bg_button_disabled.xml
    │   └── bg_image_card.xml
    └── values/
        ├── colors.xml
        ├── strings.xml
        ├── dimens.xml
        └── themes.xml
```

---

## Resource Rules

Do **not** hardcode:
- Colours
- Strings
- Dimensions

Use instead:
- `@color`
- `@string`
- `@dimen`
- `@drawable`

---

## Java Implementation

`MainActivity` must contain:

**Image array:**
```java
int[] images = {
    R.drawable.image_01,
    R.drawable.image_02,
    R.drawable.image_03,
    R.drawable.image_04,
    R.drawable.image_05
};
```

**Current image index:**
```java
int currentIndex = 0;
```

### Required Methods

| Method               | Purpose                                                                 |
|-----------------------|--------------------------------------------------------------------------|
| `showImage()`         | Display current image, update counter, update dots, update button state |
| `nextImage()`         | Move to next image, increase `currentIndex`                             |
| `previousImage()`     | Move to previous image, decrease `currentIndex`                         |
| `updateButtonState()` | Disable Previous when `currentIndex == 0`; disable Next when `currentIndex == images.length - 1` |
| `updateIndicator()`   | Update image counter and active dot                                     |

---

## Layout Requirements

Use:
- `ConstraintLayout` or `LinearLayout`
- `ImageView`
- `TextView`
- `Button`

The layout must **not** contain:
- Hardcoded colours
- Hardcoded strings
- Hardcoded dimensions

---

## Testing Checklist

| # | Action                              | Expected Result                          |
|---|--------------------------------------|-------------------------------------------|
| 1 | Open application                     | `1 / 5`, Previous disabled, Next enabled  |
| 2 | Press Next                           | `2 / 5`, both buttons enabled             |
| 3 | Press Next until final image         | `5 / 5`, Next disabled                    |
| 4 | Press Previous                       | `4 / 5`, navigation works correctly       |
| 5 | Press Previous on first image        | No crash                                  |

---

## Logbook Evidence

### Screenshots

1. **First image** — `1 / 5`, Previous disabled, Next enabled
2. **Middle image** — `3 / 5`, Previous enabled, Next enabled
3. **Last image** — `5 / 5`, Previous enabled, Next disabled

### Code Evidence

Include:
- Image array
- `nextImage()` method
- `previousImage()` method
- Button state logic
- Resource implementation

### Explanation

Images are stored in Android drawable resources. The `currentIndex` variable controls the displayed image. The application updates the `ImageView`, indicator, and button states whenever navigation occurs.

---

## Definition of Done

- [ ] Builds successfully
- [ ] Runs without crashing
- [ ] Displays five images
- [ ] Previous button works
- [ ] Next button works
- [ ] First image disables Previous
- [ ] Last image disables Next
- [ ] Uses Android resources correctly
- [ ] UI matches Exercise 1 design style
- [ ] Ready for coursework logbook