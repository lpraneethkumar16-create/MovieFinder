# MovieFinder architecture map

A movie search app built on the public OMDb API (https://www.omdbapi.com). No backend: the app calls OMDb directly.
**Screens:** Home = search screen that opens with results for a default query ("Marvel"), since OMDb has no "popular" list; typing replaces the results. Tapping a movie opens its detail (rating, plot).
(We first planned TMDB, but TMDB is blocked by several Indian ISPs, and a live demo can't depend on that.)

**Setup:** get a free API key at https://www.omdbapi.com/apikey.aspx (sent by email, activate it from the link), then add this line to `local.properties` (never committed):
```
OMDB_API_KEY=your_key_here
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
| `data` | Data | `OmdbApi`, DTOs, mappers, `MovieRepositoryImpl` | Layer 2 |
| `di` | DI | Hilt modules | Layer 3 |
| `presentation` | Presentation | ViewModels, `UiState`, UI events | Layer 4 |
| `ui` | UI | Composable screens, navigation, theme | Layer 5 |

**Data flow for one screen:**
Composable → `viewModel.onSearch()` → `SearchMoviesUseCase(query)` → `MovieRepository` (interface) → `MovieRepositoryImpl` → `OmdbApi` (Retrofit) → JSON → DTO → mapped to domain `Movie` → back up as `Result<List<Movie>>` → ViewModel maps to `UiState` in a `StateFlow` → Compose collects and redraws.
