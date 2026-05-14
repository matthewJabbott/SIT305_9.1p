# Lost & Found App
 
## Project Features
 
* Home screen with quick navigation to all core features
* Create adverts for lost or found items with contact details, description, date, and location
* Google Places Autocomplete for easy location search
* GPS support to automatically capture the device's current location
* Category-based filtering across Electronics, Pets, Wallets, and Other
* Interactive Google Maps view with all posted items plotted as markers
* Adjustable search radius slider (1–100 km) to filter map results by proximity
* Local persistence of all items across app restarts
* Clean, modern UI built entirely with Jetpack Compose
## Technology Stack
 
### Android (Client)
* Android (Kotlin)
* Jetpack Compose for all UI screens and navigation
* Google Maps Compose for interactive map rendering
* Google Places API for location autocomplete
* Google Play Services (FusedLocationProviderClient) for GPS location
* Room Database for local item persistence
* ViewModel and StateFlow for reactive UI state management
* Coroutines and Flow for asynchronous database operations
## Architecture
 
* Single-Activity pattern with Jetpack Compose Navigation (`NavHost`)
* MVVM architecture — `ItemViewModel` manages all state and database interaction
* Room Database with Flow-based reactive queries for live list updates
* Coroutine-driven database inserts and deletes on background threads
* Radius filtering logic performed in-memory using `android.location.Location.distanceBetween`
## Core Components
 
### Data Layer
 
* **Item**: Room entity storing name, phone, description, date, location label, latitude, longitude, type (`Lost` or `Found`), category, optional image URI, and timestamp
* **ItemDao**: DAO with Flow queries to stream all items or filter by category, plus insert and delete operations
* **ItemDatabase**: Singleton Room database instance managing the `items_table`
### ViewModel & State
 
* **ItemViewModel**: Exposes `items` (filtered by selected category), `allItems`, and `searchRadius` as StateFlow/Flow; handles `addItem`, `removeItem`, `setCategory`, `setRadius`, and `getItemsWithinRadius` for map proximity filtering
### UI Screens
 
* **MainActivity**: Entry point — initialises the Google Places SDK, requests location permissions, and sets up the Compose `NavHost` with routes for all screens
* **HomeScreen**: Landing screen with buttons to navigate to create an advert, view the item list, or open the map
* **AddItemScreen**: Form to create a new Lost or Found advert — includes Google Places Autocomplete, GPS current location capture, and a Save button (enabled only when name and location are filled)
* **ItemListScreen**: Scrollable list of items with category tabs, a FAB to add new items, and a button to switch to map view
* **ShowAllMapScreen**: Full Google Maps view with markers for all items, filterable by an adjustable radius slider
## Getting Started
 
1. Clone the repository: `git clone https://github.com/matthewJabbott/SIT305_9.1p.git`
2. Open the project in Android Studio
3. Add your Google Maps and Places API key to `AndroidManifest.xml` under the `com.google.android.geo.API_KEY` meta-data entry and initialise it in `MainActivity`
4. Ensure you have the required Android SDK installed
5. Build and run the app on an emulator or physical device
> **Note:** Location permissions (`ACCESS_FINE_LOCATION` and `ACCESS_COARSE_LOCATION`) are requested at runtime on first launch.
 
## Project Structure
 
```
├── app
│   ├── src
│   │   ├── main
│   │   │   ├── java
│   │   │   │   └── com.example.sit305_91p
│   │   │   │       ├── AddItemScreen.kt
│   │   │   │       ├── HomeScreen.kt
│   │   │   │       ├── Item.kt
│   │   │   │       ├── ItemDao.kt
│   │   │   │       ├── ItemDatabase.kt
│   │   │   │       ├── ItemScreens.kt
│   │   │   │       ├── ItemViewModel.kt
│   │   │   │       ├── MainActivity.kt
│   │   │   │       └── MapScreens.kt
│   │   │   ├── res
│   │   │   │   └── values
│   │   │   │       ├── colors.xml
│   │   │   │       ├── strings.xml
│   │   │   │       └── themes.xml
│   │   │   └── AndroidManifest.xml
│   │   └── test
│   └── build.gradle.kts
├── gradle
└── build.gradle.kts
```
 
## Key Implementation Details
 
### Location & Mapping
 
* The Google Places Autocomplete overlay lets users search for any location by name; the selected place's `LatLng` is stored alongside the human-readable label
* The "Get Current Location" button uses `FusedLocationProviderClient.lastLocation` to populate coordinates from the device's GPS
* The map screen renders all stored items as `Marker` composables and re-filters them reactively as the radius slider is adjusted, using `android.location.Location.distanceBetween` to calculate distances in kilometres
### Item Persistence
 
* Every new advert is immediately inserted into Room via a coroutine in `ItemViewModel`, keeping the main thread free
* The `ItemDao` Flow queries keep the list screen in sync automatically — no manual refresh needed
* Items persist across app restarts
### Navigation
 
* Jetpack Compose Navigation manages all screen transitions from a single `NavHost` in `MainActivity`
* The back stack is managed with `popBackStack()` after saving a new item, returning the user to the previous screen
## Testing
 
* Unit tests located in `src/test/java/com/example/sit305_91p/`
* Instrumented tests located in `src/androidTest/java/com/example/sit305_91p/`
* Instructions for running tests:
  1. Open the project in Android Studio
  2. Ensure your emulator is running
  3. Run tests from the Run menu or using Gradle commands
