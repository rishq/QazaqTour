# Live 3D navigation in the Tracker tab

## Findings
- Compose + Navigation Compose, Koin, Room. Tracker had no map.
- MapLibre Android 11.6.1. Official MapLibre Native has no 3D terrain mesh (development branch only).
- `demotiles.maplibre.org` DEM returns 404 around Almaty.
- `router.project-osrm.org` ignores the profile: walking routes got car durations.
- Recording: `TrackingForegroundService` + JSON session store. Elapsed time was approximated on restore.

## Decisions
| Area | Choice |
|---|---|
| Map | OpenFreeMap dark vector style; offline asset style when there is no network |
| Buildings | `FillExtrusionLayer` on OSM `render_height` |
| Relief | Hillshade from AWS Terrarium DEM. No 3D terrain mesh, no unofficial SDK forks |
| Puck and camera | MapLibre `LocationComponent` fed from FusedLocation |
| Routing | FOSSGIS OSRM (`routing.openstreetmap.de`), keyless, with steps. Fair use, not for heavy traffic |
| Search | Nominatim on submit, plus long-press on the map |
| Speed limit | OSM `maxspeed` via Overpass, car and bike only; "—" when unknown |
| Guidance | Runs while the screen is visible (screen kept on). Recording continues in the background |

## Phases
1. Analysis
2. 3D map: `NavigationMapView`
3. GPS: UI location flow, persisted session clock
4. Navigation: `NavigationEngine`, `LiveNavViewModel`
5. UI: `LiveMapOverlay`
6. Integration into `TrackerScreen`
7. Build, unit tests, emulator run
