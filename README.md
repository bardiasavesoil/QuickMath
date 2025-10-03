# QuickMath – Android Math Quiz Game

QuickMath is an Android app built in Kotlin that challenges users with fast-paced arithmetic questions.  
Players can customize the number of questions, select which math operators to include, and track their performance with a scoring and leaderboard system.

---

## Implemented Features
- ✅ User login (by username input)  
- ✅ Choose number of questions (5, 10, 20, or custom)  
- ✅ Choose operators (+, −, ×, ÷)  
- ✅ Randomly generated math questions  
- ✅ Timer & progress tracking per quiz session  
- ✅ Scoring system (starts at 1000, deductions for incorrect answers or slow times)  
- ✅ Limited lives (3 hearts shown visually)  
- ✅ AdMob banner integration (sample ad unit)  
- ✅ Stats page with:
  - Score
  - Total time
  - Average time per question
  - Lives left
  - Personal best (stored locally)
  - Leaderboard (via Firebase Firestore)

---

## Tech Stack Used
- **Language:** Kotlin  
- **Framework:** Android SDK  
- **UI:** XML Layouts + AppCompat  
- **Data:** SharedPreferences (local best score), Firebase Firestore (leaderboard)  
- **Ads:** Google Mobile Ads SDK (AdMob)  

---

## Project Structure
- `MainActivity.kt` → Entry screen. User enters username, chooses number of questions & operators.  
- `QuestionActivity.kt` → Handles displaying math questions, answer input, timer, and hearts (lives). Integrates AdMob banner ads.  
- `QuickMath.kt` → Core game logic. Generates random questions, checks answers, updates score & lives.  
- `StatsActivity.kt` → Shows results, best score, leaderboard (Firestore), and share option.  

---

## Enjoy the game! :)
