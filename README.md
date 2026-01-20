# Field Agent Directory

A lightweight, offline-first Android application built with Kotlin to help field agents browse a directory of colleagues and view their profiles, even with limited connectivity.

## 🚀 Setup Instructions

1.  **Clone the Repository**
    ```bash
    git clone [https://github.com/yourusername/field-agent-directory.git](https://github.com/yourusername/field-agent-directory.git)
    ```
2.  **Open in Android Studio**
    * File -> Open -> Select the project folder.
    * Wait for Gradle sync to complete.
3.  **API Key**
    * This project uses the public API `https://dummyjson.com`, so no API key is required.
4.  **Run the App**
    * Select a device/emulator (Minimum SDK 24).
    * Click the "Run" (Play) button.

## 🛠 Libraries Used

* **Architecture:**
    * `MVVM` (Model-View-ViewModel) with Clean Architecture principles.
    * `Hilt` for Dependency Injection.
    * `Jetpack Navigation Component` for single-activity navigation.
* **Data & Networking:**
    * `Retrofit` + `OkHttp` for REST API communication.
    * `Room Database` for local caching and offline support.
    * `Paging 3` for efficient list loading and infinite scrolling.
    * `DataStore` for persisting user preferences (Settings).
* **Concurrency:**
    * `Coroutines` + `Flow` for asynchronous operations.
    * `WorkManager` for background synchronization.
* **UI:**
    * `XML` Views with ViewBinding.
    * `Coil` for efficient image loading.
    * `SwipeRefreshLayout` for manual data updates.

## 📝 Assumptions Made

1.  **Simplified API:** The `https://dummyjson.com/users` endpoint provides limited nested data in the list view. To show rich details (Address, Bank, etc.) in the Profile screen without an extra network call, we fetch the full `UserDto` during the initial list load and store it locally.
2.  **Single Source of Truth:** The UI **only** observes the local Room database. The network layer's sole job is to put data into the database.
3.  **Search limitations:** The backend search API supports basic query parameters. Local search in offline mode would require Full Text Search (FTS) in Room (not implemented in this v1 scope, but architecture supports it).
4.  **Images:** Images are cached by Coil's internal disk cache, not strictly in Room.

---
