# MainLibrary for Android

`MainLibrary` is a comprehensive Android UI toolkit and utility library providing custom ViewPager indicators, RTL view pagers, circular progress wheels, text drawables, layout state management, animations, and base architectural components.

---

## Features

- 📱 **ViewPager & Indicators**:
  - `RtlViewPager`: ViewPager with native Right-to-Left (RTL) layout support.
  - `InkPageIndicator`: Material ink-style page indicator for ViewPagers.
  - `CircleIndicator` & `SpringIndicator`: Animated indicators with smooth physics.
  - `NoneSwipeViewPager` & `MultiTouchViewPager`: Controllable swipe ViewPagers.

- 🎨 **Custom Views & Visuals**:
  - `ProgressWheel`: Smooth, customizable spinning progress view.
  - `Stateslayoutview`: Manage empty, loading, error, and content UI states easily.
  - `TextDrawable`: Render text letters as round or rectangular vector drawables (avatar placeholders).
  - `CircleView`: Custom circular background and view layout.

- 💫 **Animations & Transitions**:
  - Material Circular Reveal animations (`RevealFrameLayout`, `RevealLinearLayout`, `ViewAnimationUtils`).

- 📐 **RecyclerView Decorations & Behaviors**:
  - `DividerDecoration`, `GridDividerDecoration`, `InsetDecoration`.
  - CoordinatorLayout Behaviors: `BottomNavigationBehavior`, `RelativeLayoutBehavior`.

- 🏗 **Base Architecture Components**:
  - `BaseActivity`, `BaseFragmentLegacyRefactor`, `BaseBottomSheetLegacyRefactor`, `BaseDialogLegacyRefactor`.

---

## Installation

### Option 1: JitPack (Public or Private Repository)

1. Add the JitPack repository to your root `settings.gradle` (or `build.gradle`):

```groovy
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { 
            url 'https://jitpack.io'
            // Required if repository is PRIVATE:
            credentials { username = "YOUR_JITPACK_AUTH_TOKEN" }
        }
    }
}
```

2. Add the dependency in your module's `build.gradle`:

```groovy
dependencies {
    implementation 'com.github.YourUsername:everything:mainlibrary-v1.0.0'
}
```

---

### Option 2: Local Project Module (Within Same Repository)

In `settings.gradle`:
```groovy
include ':app', ':mainlibrary'
```

In `app/build.gradle`:
```groovy
dependencies {
    implementation project(':mainlibrary')
}
```

---

## Usage Examples

### 1. RTL ViewPager with Ink Page Indicator

```xml
<com.sons.jawad.mainlibrary.supportViews.viewPagers.RtlViewPager
    android:id="@+id/viewPager"
    android:layout_width="match_parent"
    android:layout_height="match_parent" />

<com.sons.jawad.mainlibrary.viewPagerIndicator.inkPageIndicator.InkPageIndicator
    android:id="@+id/indicator"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    app:dotDiameter="8dp"
    app:dotGap="12dp"
    app:animationDuration="300"
    app:pageColor="@color/gray"
    app:currentPageColor="@color/colorPrimary" />
```

```kotlin
val viewPager = findViewById<RtlViewPager>(R.id.viewPager)
val indicator = findViewById<InkPageIndicator>(R.id.indicator)

viewPager.adapter = MyPagerAdapter(supportFragmentManager)
indicator.setViewPager(viewPager)
```

---

### 2. Layout State Manager (`Stateslayoutview`)

```xml
<com.sons.jawad.mainlibrary.views.Stateslayoutview
    android:id="@+id/stateLayout"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <!-- Normal Content View -->
    <androidx.recyclerview.widget.RecyclerView
        android:id="@+id/recyclerView"
        android:layout_width="match_parent"
        android:layout_height="match_parent" />

</com.sons.jawad.mainlibrary.views.Stateslayoutview>
```

```kotlin
val stateLayout = findViewById<Stateslayoutview>(R.id.stateLayout)

// Show Loading State
stateLayout.showLoading()

// Show Normal Content
stateLayout.showContent()

// Show Empty State
stateLayout.showEmpty()

// Show Error State
stateLayout.showError()
```

---

### 3. TextDrawable (Avatar Generator)

```java
TextDrawable drawable = TextDrawable.builder()
    .beginConfig()
        .textColor(Color.WHITE)
        .toUpperCase()
    .endConfig()
    .buildRound("A", ColorGenerator.MATERIAL.getRandomColor());

imageView.setImageDrawable(drawable);
```

---

## License

```
Copyright (c) 2025
Licensed under the Apache License, Version 2.0.
