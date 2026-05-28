# SkifApp

Android application that displays a list of random users fetched from the [Random User API](https://randomuser.me/). Users can browse a home screen with user cards and tap into a detail screen to view extended profile information.

## Features

- Browse 20 random users in a scrollable list
- View detailed user profile with 5+ fields
- Offline-first caching (in-memory Room database)
- Typed error handling with user-friendly messages
- Type-safe navigation between screens

## Tech Stack

| Category      | Technology                                               |
| ------------- | -------------------------------------------------------- |
| Language      | Kotlin 2.2.10                                            |
| UI            | Jetpack Compose (BOM 2026.02.01), Material 3             |
| Architecture  | MVVM + Clean Architecture (Data / Domain / Presentation) |
| DI            | Hilt 2.59.2                                              |
| Networking    | Retrofit 3.0.0, OkHttp 5.3.2                             |
| Serialization | kotlinx.serialization                                    |
| Local DB      | Room 2.8.4                                               |
| Navigation    | Jetpack Navigation Compose 2.9.0 (type-safe)             |
| Image Loading | Coil 2.7.0                                               |
| Async         | Kotlin Coroutines + StateFlow                            |
| Testing       | JUnit 4, MockK, kotlinx-coroutines-test                  |

## Architecture

```
app/src/main/java/com/skif/app/
├── data/                    # Data layer
│   ├── api/service/         # Retrofit service interfaces
│   ├── local/               # Room database, DAOs, entities
│   ├── mapper/              # DTO ↔ Entity ↔ Domain mappers
│   ├── models/response/     # Network DTOs (@Serializable)
│   └── repository/          # Repository implementations
├── di/                      # Hilt modules
├── domain/                  # Domain layer (pure Kotlin)
│   ├── model/               # Domain models
│   ├── repository/          # Repository interfaces
│   └── usecase/             # Use cases
├── ui/                      # Presentation layer
│   ├── detail/              # Detail screen + ViewModel
│   ├── home/                # Home screen + ViewModel
│   ├── navigation/          # Type-safe route definitions + NavHost
│   └── theme/               # Material 3 theme
└── util/                    # Shared utilities
    ├── network/             # DataResult, AppError, safeApiCall
    └── ui/                  # Reusable composables, UiText
```

## Getting Started

### Prerequisites

- Android Studio Ladybug or newer
- JDK 11+
- Android SDK 36

### Build & Run

```bash
# Build debug APK
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug
```

### Run Tests

```bash
# Unit tests
./gradlew test

# Instrumented tests
./gradlew connectedAndroidTest
```

### Lint

```bash
./gradlew lint
```

## API

The app uses the [Random User API](https://randomuser.me/):

```
GET https://randomuser.me/api/?results=20
```

No API key required.

## Project Configuration

- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 36
- **Compile SDK:** 36
- **Build system:** Gradle with Kotlin DSL
- **Version catalog:** `gradle/libs.versions.toml`
- **Annotation processing:** KSP (not kapt)

## CI/CD

GitHub Actions workflow (`.github/workflows/pr-checks.yml`) runs on every pull request:

1. **Lint** — `./gradlew lint` (uploads HTML report on failure)
2. **Unit Tests** — `./gradlew test` (runs only after lint passes, uploads reports on failure)

Both jobs use Gradle caching and concurrency control to cancel outdated runs.

## Git Hooks

A `pre-push` hook runs `./gradlew lint` before every push. If lint fails, the push is blocked.

