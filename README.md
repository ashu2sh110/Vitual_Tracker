# VitualTracker

A modern Android application built with Jetpack Compose to track health vitals and provide automated reminders.

## 🚀 Features
- **Vitals Monitoring:** Log and track health statistics through a modern UI.
- **Automated Reminders:** Integrated with **WorkManager** to trigger notifications every 5 hours, ensuring you never forget to check your vitals.
- **Local Storage:** Uses **Room Database** for fast, offline-first data persistence.
- **Modern UI:** Built entirely using **Jetpack Compose** and **Material 3**.

## 🛠️ Tech Stack
- **Language:** [Kotlin](https://kotlinlang.org/)
- **UI:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3)
- **Background Tasks:** [WorkManager](https://developer.android.com/topic/libraries/architecture/workmanager)
- **Database:** [Room](https://developer.android.com/training/data-storage/room)
- **Architecture:** MVVM (Model-View-ViewModel)

## 📂 Project Structure
- `MainActivity.kt`: Entry point; initializes the UI and schedules the `ReminderWorker`.
- `ui/`: Contains Compose screens and UI logic.
- `worker/`: Contains background processing logic for reminders.
- `data/`: Room database entities, DAOs, and repository.

## ⚙️ Getting Started

### Prerequisites
- Android Studio Ladybug or newer.
- Android SDK 34+.
- A device or emulator running Android 8.0 (API 26) or higher.

### Installation
1. Clone the repository:
   
