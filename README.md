# Quotify

Quotify is an offline-first inspirational quotes app built with Jetpack Compose and the MVVM pattern. It features a polished Material 3 UI, onboarding flow, splash animation, navigation drawer with theme controls, and three primary surfaces: Quotes, Self Notes, and Saved Quotes.

## Highlights

- **50 curated categories** with 500+ locally generated quotes each—no network dependency.
- **Interactive quotes list**: filter by category, like, dislike (to hide), and share with friends.
- **Self Notes**: create, view, and delete personal reflections.
- **Saved Quotes**: revisit favorites, see their categories, and remove if desired.
- **Navigation experience**:
  - Splash → onboarding (one-time) → main home with bottom navigation.
  - Drawer shows branding plus rate/share/privacy/contact shortcuts.
  - Theme toggle (System/Light/Dark) persists via DataStore and affects the whole app.
- **Material You inspired palette** with dynamic color support on Android 12+ while staying attractive on older versions.

## Architecture & Tech Stack

- **Language / UI**: Kotlin, Jetpack Compose, Material3.
- **Navigation**: `androidx.navigation-compose`.
- **State management**: MVVM with `androidx.lifecycle` ViewModels.
- **Persistence**: Jetpack DataStore (Proto) for onboarding, saved quotes, notes, disliked IDs, and theme preference.
- **Build**: Gradle Kotlin DSL, Compose BOM, target/compile SDK 36.

## Project Structure

```
app/
 ├── src/main/java/com/zatswahm/quotify
 │   ├── data/        # Local data sources, repository, static quotes
 │   ├── model/       # Quote, SelfNote, ThemeMode, etc.
 │   ├── ui/          # Root app entry + composable screens
 │   └── ui/theme/    # Color palette, typography, theme switching
 └── src/main/res     # Icons, strings, themes, assets
```

## Getting Started

1. **Clone** the repo and open in Android Studio Giraffe or newer.
2. Ensure the latest Kotlin/Compose tooling is installed.
3. **Build & run** on an Android 8.0 (API 26) or higher device/emulator:
   ```bash
   ./gradlew assembleDebug
   ```
4. Launch the app; onboarding will appear once, then the splash leads into the home experience.

## Customizing Quotes

All quotes live in `LocalQuotesProvider`. Each category defines its keywords and templated sentences:

- To tweak copy, edit sentence templates and vocab lists.
- To add/remove categories, adjust `categorySeeds` and (optionally) `keywordBank`.
- Every quote is generated offline at runtime to keep the APK size manageable while ensuring uniqueness.

## License

Released under the [MIT License](LICENSE).

