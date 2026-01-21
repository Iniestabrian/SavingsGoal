# Goal

# Goal Android App

A simple Android application to manage and track your goals.  

---


 # Architecture Overview

The app follows Clean Architecture combined with MVVM. The goal was to keep the code organized and easy to test.
Presentation (UI): Built with Jetpack Compose using Unidirectional Data Flow. The UI simply reacts to a single state object provided by the ViewModel.
Domain (Logic): Uses Use Cases to handle specific actions (like creating a goal). This keeps business logic separate from the UI.
Data (Storage): Uses Room as the single source of truth. All data flows reactively via Kotlin Flows, so the UI updates automatically whenever the database changes.

# Key Assumptions
Offline First: I assumed the app should work perfectly without internet. All goals and transactions are saved locally.
Shared UI: I assumed Deposit and Withdrawal are similar enough to share a single screen template. This keeps the design consistent and the code dry.
Safety: I used SavedStateHandle so that if the system kills the app in the background, the user doesn't lose their place (e.g., the specific Goal ID stays loaded).

# Trade-offs & Limitations


**1. Pre-configured Demo Data**
To ensure the app is "test-ready" immediately upon installation, certain values—such as linked bank account details—are pre-populated. This allows the reviewer to test transaction logic without manual onboarding.

**2. Notification Service**
Push notifications were intentionally excluded from this sprint to focus on the robustness of the Room persistence layer and Clean Architecture. The repository layer is, however, prepared for an easy integration of a notification service in future updates.

## Unified Transaction Screen
Decision: I used one screen for both Deposit and Withdraw.
Trade-off: It makes the code much smaller and easier to manage now. However, if Withdrawals become much more complex later (like adding tax or fees), the screen might eventually need to be split.

 ## Result Wrapper
Decision: I used a simple Results<T> class for error handling.
Trade-off: It’s great for a quick, readable UI. In a massive enterprise app, I would swap this for more detailed error codes (Network vs. Database errors).
 ## List Filtering
Decision: Filtering the transaction history happens in the ViewModel.
Limitation: This is perfect for hundreds of items. If a user had tens of thousands of transactions, I would move the filtering directly into the SQL queries using the Paging 3 library to save memory.
## Tech Stack
Jetpack Compose (Material 3)
Hilt (Dependency Injection)
Room (Local Database)
Coroutines & Flow (Async Logic)













## Prerequisites

Before running the app, make sure you have:

- [Android Studio](https://developer.android.com/studio) installed
- JDK 11 or higher
- Android SDK and emulator/device configured

---

## Getting Started

Follow these steps to clone and run the app:

### 1. Clone the repository
```bash
git clone https://github.com/Iniestabrian/SavingsGoal.git






2. Open the project in Android Studio

Launch Android Studio

Click File → Open

Navigate to the cloned repository folder and select it

3. Build the project

Android Studio will sync Gradle automatically

Wait until all dependencies are downloaded

4. Run the app

Connect a physical device via USB or start an emulator

Click the Run ▶️ button in Android Studio

Select the target device/emulator









