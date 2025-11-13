# Cyberpunk Hacker Toolkit UI for Android

This project is a native Android implementation of a futuristic, cyberpunk hacker's toolkit interface. It began as a design concept created in Figma Make and this repository represents the effort to bring that static design to life using the full power of Jetpack Compose.

Its primary purpose is to serve as a stunning demonstration of advanced Jetpack Compose visual effects, clean architecture, and modern Android development practices.

**[View the Original Design on Figma Make](https://www.figma.com/make/C8RMCeQbAG6fDn73XLmcXk/Cyberpunk-Hacker-Toolkit-UI?t=hcQhP75NkXoEHhoW&fullscreen=1)**


![Cyberpunk Hacker Toolkit UI for Android](demo.gif)

## Features

-   **Futuristic UI/UX:** A highly stylized interface inspired by cyberpunk, glitch art, and hacker culture.
-   **Advanced Visual Effects:** The app is a showcase of custom-built visual effects using Jetpack Compose's drawing APIs:
    -   **CRT Effect:** A retro cathode-ray tube monitor effect with flicker and scanlines.
    -   **Chaos Glitch:** An interactive, chaotic glitch animation on text elements.
    -   **Neon Glow:** An idiomatic and performant text glow effect.
    -   **Animated Scanlines:** A subtle, scrolling scanline overlay to enhance the retro-tech feel.
-   **Dynamic & Interactive:** The UI is not static; it features animations, expandable list items, and interactive components that trigger effects.
-   **Haptic Feedback:** Key interactions provide tactile feedback using `HapticFeedbackConstantsCompat` to enhance the user experience.
-   **Clean & Scalable Architecture:** Built on a modern MVVM architecture with a clear separation of concerns.
-   **Edge-to-Edge Display:** The application correctly utilizes the entire screen space, drawing behind the system bars for an immersive experience.

### Previews

ChaosGlitchText

![ChaosGlitchText](demo2.gif)

CRTBox

![CRTBox](demo3.gif)

NeonGlowText

![NeonGlowText](demo4.gif)

GlitchText

![GlitchText](demo5.gif)

## Tech Stack & Architecture

This project is built with a modern, robust, and scalable tech stack, adhering to the latest Android development standards.

-   **Language:** [Kotlin](https://kotlinlang.org/) 100%
-   **UI Toolkit:** [Jetpack Compose](https://developer.android.com/jetpack/compose)
-   **Architecture:** Model-View-ViewModel (MVVM)
-   **Dependency Injection:** [Koin](https://insert-koin.io/) for simple and pragmatic DI.
-   **Asynchronous Programming:** Kotlin Coroutines and Flow for managing background tasks and data streams.
-   **Build System:** Gradle with [Version Catalogs](https://docs.gradle.org/current/userguide/version_catalogues.html) (`libs.versions.toml`).

## Project Structure

The codebase is organized into logical packages to maintain a clean and navigable structure.

```
com.umain.cyberpunk
├── data/              # Repository and data models (Tool, ToolSectionModel)
├── di/                # Koin dependency injection module
└── ui/
    ├── components/    # Reusable, stateless UI components (CRTBox, ChaosGlitchText, etc.)
    ├── effects/       # Custom Compose Modifiers (neonGlow, scanlines, etc.)
    ├── screens/       # Screen-level composables and their ViewModels
    └── theme/         # App-wide theme, colors, and typography
```

## Key Components & Effects

A significant part of this project was creating custom, reusable Composables and Modifiers to achieve the desired aesthetic.

-   **`CRTBox`**: A container composable that applies a CRT monitor effect to any content placed inside it. It simulates flicker, chromatic aberration, and scanlines by manipulating graphics layers.
-   **`ChaosGlitchText`**: A powerful text component that animates with a chaotic, slicing glitch effect. It can be triggered manually by tapping or can run automatically on a timer.
-   **`neonGlow` Modifier**: An idiomatic and performant `Modifier` that uses `graphicsLayer`'s shadow properties to create a configurable glow around any composable, avoiding expensive blur operations.
-   **`scanlines` Modifier**: A custom `Modifier` that draws an animated, scrolling scanline overlay on any composable's background.

## Getting Started

To build and run this project yourself:

1.  Clone the repository
2.  Open the project in the latest stable version of Android Studio.
3.  Let Gradle sync and download the required dependencies.
4.  Build and run the application on an Android emulator or a physical device.

## Design Origin

The UI/UX for this application was originally designed in [Figma](https://www.figma.com/make/C8RMCeQbAG6fDn73XLmcXk/Cyberpunk-Hacker-Toolkit-UI?t=hcQhP75NkXoEHhoW&fullscreen=1) as part of the Figma Make community showcase. The goal was to create a visually rich and atmospheric interface that felt both powerful and chaotic.

This project serves as a testament to how a detailed design vision can be faithfully and dynamically ported to a native mobile experience with modern tools like Jetpack Compose. The ability to create custom drawing modifiers and control animations at a granular level was key to achieving the final result.