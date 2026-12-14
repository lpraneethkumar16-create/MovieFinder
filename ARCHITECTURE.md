# MovieFinder architecture map

A movie browser built on the public TMDB API (https://www.themoviedb.org). No backend: the app calls TMDB directly.

**Setup:** create a free TMDB account, copy the "API Read Access Token" from Settings → API, and add this line to `local.properties` (never committed):
```
TMDB_ACCESS_TOKEN=your_token_here
```

```
ui (Compose)  ──>  presentation (ViewModel)  ──>  domain (UseCases, models, Repository interface)
                                                        ^
                         data (Retrofit, DTOs, RepositoryImpl) ─┘   implements the domain interface
di (Hilt modules) wires data implementations to domain interfaces.
```

**Dependency rule:** arrows point inward. `domain` knows nothing about Android, Retrofit, Room or Compose.
`data` depends on `domain` (it implements `MovieRepository`), never the other way round.

| Package | Layer | Contains | Added in |
|---|---|---|---|
| `domain` | Domain | `Movie`, `MovieRepository` (interface), use cases, `Result` | Layer 1 |
| `data` | Data | `TmdbApi`, DTOs, mappers, `MovieRepositoryImpl` | Layer 2 |
| `di` | DI | Hilt modules | Layer 3 |
| `presentation` | Presentation | ViewModels, `UiState`, UI events | Layer 4 |
| `ui` | UI | Composable screens, navigation, theme | Layer 5 |

**Data flow for one screen:**
Composable → `viewModel.onSearch()` → `GetPopularMoviesUseCase()` → `MovieRepository` (interface) → `MovieRepositoryImpl` → `TmdbApi` (Retrofit) → JSON → DTO → mapped to domain `Movie` → back up as `Result<List<Movie>>` → ViewModel maps to `UiState` in a `StateFlow` → Compose collects and redraws.
