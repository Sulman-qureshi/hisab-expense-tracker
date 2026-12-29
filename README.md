# Hisab — Android Expense Tracker

Hisab is a personal expense tracker I built for everyday household spending in Pakistan. Salary and freelance income go in on one side; rent, groceries, bills and fuel go out on the other. The home screen keeps three things visible at all times: how much is left this month, how much of the monthly budget is used, and which categories are taking the most.

It is a portfolio project, built to practise a clean Android setup end to end — Compose UI, a ViewModel holding screen state, and Room for on-device storage. There is no account and no server; entries stay on the phone.

![Hisab home screen](docs/screenshot.png)

## Features

- Monthly balance summary with income and expense totals for the current month
- Monthly budget progress (Rs 75,000 limit by default) with the remaining amount in plain words
- Category breakdown ranked by spend — housing, groceries, bills, transport, dining, health
- Recent activity list with All / Expenses / Income filters
- Add-entry bottom sheet with expense/income toggle, category chips and basic validation
- Amounts stored in paisa as integers, so totals do not drift on floating point rounding
- First launch seeds a sample month so the home screen is not empty while trying the app

## Tech stack

- Kotlin
- Jetpack Compose with Material 3
- Room (entries table, DAO with Flow queries)
- ViewModel + StateFlow for UI state
- Gradle (Kotlin DSL), min SDK 26, target SDK 34

## Project structure

```
app/src/main/java/com/sulman/hisab/
├── MainActivity.kt          entry point, wires the repository into the ViewModel
├── HisabApp.kt              Application class, owns the repository
├── data/
│   ├── model/Entry.kt       Entry, EntryType, Category
│   ├── local/               Room entity, DAO and database
│   └── repository/          month queries, inserts, first-launch sample data
├── ui/
│   ├── HomeViewModel.kt     screen state, totals, budget and category maths
│   ├── screens/             HomeScreen, AddEntrySheet
│   ├── components/          balance/budget/category cards, entry row
│   └── theme/               colours and typography
└── util/Money.kt            rupee formatting (en-PK)
preview/index.html           browser preview of the home screen
```

## Running it

**Android app:** open the project folder in Android Studio (Hedgehog or newer), let Gradle sync, then run the `app` configuration on an emulator or device running Android 8.0+.

**Browser preview:** open `preview/index.html` in any browser — no build step or server needed. The preview mirrors the home screen with sample December figures, and the **+ Add entry** button works: adding an expense or income updates the balance, budget bar, category breakdown and activity list straight away.

## Notes

- The monthly budget limit is currently a constant in `HomeViewModel` (`monthlyBudgetPaisa`). Making it editable from Settings is the next thing I would add.
- Activity, Budget and Settings tabs are placeholders for now; the home screen is the finished part.
- Sample entries are only inserted when the database is empty.

## LinkedIn / GitHub listing

**Name:** Hisab — Android Expense Tracker (Kotlin & Jetpack Compose)

**Description:** A personal finance portfolio project for tracking monthly income, household expenses and budget progress in rupees. Built with Kotlin, Jetpack Compose and Material 3, with Room for offline on-device storage and a ViewModel + StateFlow architecture. Features a balance summary, monthly budget tracking, category-wise spending breakdown, activity filters and an add-entry flow with validation.

**Skills:** Kotlin, Android Development, Jetpack Compose, Material Design, Room Database, MVVM, StateFlow, Gradle, Mobile UI Design
