# Yala — Android Base Project

A multi-module Android project built with Jetpack Compose and Clean Architecture.

---

## Architecture

The project follows **Clean Architecture** with a strict dependency rule: outer layers depend on inner layers, never the reverse.

```
feature  ──►  domain  ◄──  data
   │              ▲
   └──►  common-ui
              ▲
           common
```

| Layer | Module | Responsibility |
|---|---|---|
| Presentation | `feature:*` | Screens, ViewModels, navigation hosts |
| UI shared | `common-ui` | Compose components, theme, UI models, string resources |
| Domain | `domain` | Repository interfaces, use cases |
| Data | `data` | Repository implementations, networking, Room, DataStore |
| Shared utils | `common` | Constants, routes, extension functions, utils |
| Shared models | `common-model` | Data models shared between layers |
| Analytics | `analytics` | Analytics abstraction (BaseAnalytics, trackers) |
| App | `app` | Application entry point, DI graph root, notification routing |

### Module dependency graph

```
app
 ├── common
 ├── common-ui
 ├── common-model
 ├── domain
 ├── data
 ├── analytics
 ├── feature:authentication
 └── feature:home
         └── (For example profile / settings)

data
 ├── common-model
 ├── common
 └── domain

domain
 └── (no Android deps — pure Kotlin)
```

---

## Key Patterns

### State management
- `MutableStateFlow` for UI state fields (email, password, isLoading, etc.)
- `Channel` + `receiveAsFlow()` for one-shot UI events (`GlobalUiEvent` sealed interface)
- Events: `NavigateToHome`, `ShowSnackbar`

### Navigation
- Type-safe routes using `@Serializable` objects (kotlinx-serialization)
- `AppRoute` sealed interface as the base for all destinations
- Navigation hosts per feature (`NavigationAuthHost`, etc.)
- Push notification destinations routed through `LauncherViewModel.pendingNotificationDestination`

### Localized UI messages
`UiText` sealed class unifies static string resources and dynamic strings across domain and data layers without Android dependencies in `domain`.

### Gson deserialization
Custom `JsonObject` extension functions in `data/ext`:
- `getStringOrNull`, `getIntOrNull`, etc. — return nullable, log + report to Crashlytics in prod, throw in debug
- `requireString`, `requireInt`, etc. — throw `JsonParseException` on missing or wrong-type fields

---

## Tech Stack

### Core
| Library | Version |
|---|---|
| Kotlin | JVM 17 toolchain |
| Jetpack Compose BOM | 2026.04.01 |
| Material 3 | (from BOM) |
| Navigation Compose | 2.9.8 |
| kotlinx.serialization | 1.11.0 |
| kotlinx.collections.immutable | 0.4.0 |

### Dependency Injection
| Library | Version |
|---|---|
| Dagger Hilt | 2.59.2 |
| Hilt Navigation Compose | 1.3.0 |
| Hilt Work | 1.3.0 |

### Networking
| Library | Version |
|---|---|
| Retrofit | 3.0.0 |
| OkHttp Logging Interceptor | 5.3.2 |
| Gson | 2.14.0 |

### Persistence
| Library | Version |
|---|---|
| Room | 2.8.4 |
| DataStore Preferences | 1.2.1 |

### Firebase
| Library | Version |
|---|---|
| Firebase BOM | 34.9.0 |
| Analytics | — |
| Crashlytics | — |
| Remote Config | — |
| Cloud Messaging (FCM) | — |

### UI & Media
| Library | Version |
|---|---|
| Coil (Compose) | 3.4.0 |
| Material Icons Extended | 1.7.8 |
| ConstraintLayout Compose | 1.1.1 |

### Utilities
| Library | Version |
|---|---|
| Timber | 5.0.1 |
| WorkManager KTX | 2.11.2 |
| Play Services Auth | 21.3.0 |
| Core Library Desugaring | 2.1.5 |

---

## Build Setup

### Build tool
Gradle with **buildSrc** convention scripts:
- `Config.kt` — SDK versions, versionCode/versionName
- `Versions.kt` — all dependency versions in one place
- `Libraries.kt` — dependency string constants
- `Environment.kt` — per-flavor configuration (BASE_URL, applicationId, appName)
- `BuildEnums.kt` — flavor enum (`Dev`, `Prod`)

### Flavors & Build types

| Flavor | Description |
|---|---|
| `Dev` | Development environment, separate applicationId |
| `Prod` | Production environment |

| Build type | Minify | Debuggable |
|---|---|---|
| `debug` | No | Yes |
| `release` | Yes | No |
| `releaseDebuggable` | No | Yes |

`BASE_URL` is injected at compile time as a `BuildConfig` field per flavor.

### SDK targets
- `minSdk` 23
- `targetSdk` / `compileSdk` 36
