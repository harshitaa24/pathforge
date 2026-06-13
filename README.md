# 🚀 PathForge

### *Know your coding gaps. Fix them strategically.*

PathForge is an intelligent **LeetCode profile analyzer** that fetches real coding data and provides personalized insights into weak topics, difficulty gaps, consistency patterns, and structured learning roadmaps.

Instead of generic advice or self-reported assessments, PathForge analyzes a user's **actual LeetCode problem-solving history** to recommend what to improve and how to improve it.

---

## ✨ Features

### 🔐 Authentication

* User Signup & Login
* Secure user data storage
* Session-based login flow

### 📊 Real LeetCode Analytics

PathForge connects to your **public LeetCode profile** using the **LeetCode GraphQL API** and fetches:

* Total problems solved
* Difficulty distribution (Easy / Medium / Hard)
* Contest rating
* Submission activity
* Topic-wise problem solving

---

### 🧠 Smart Topic Intelligence

Automatically identifies:

* 🔴 **Weak Topics** — areas with very low exposure
* 🟡 **Moderate Topics** — topics needing more practice
* 🟢 **Strong Topics** — consistently practiced areas

---

### 📈 Readiness Score

PathForge generates a **0–100 Interview Readiness Score** based on:

* Topic mastery
* Consistency
* Contest performance
* Problem difficulty balance

---

### 🔥 Coding Profile Badge

PathForge categorizes users into coding profiles using intelligent rule-based analysis.

Examples:

* 🌱 Beginner Explorer
* 🔥 Consistent Grinder
* ⚡ Balanced Solver
* 🏆 Contest Warrior

---

### 📅 Consistency Tracking

Tracks:

* Coding streaks
* Submission activity
* Problem-solving consistency

to help users maintain momentum.

---

### 🛣️ Personalized Learning Roadmap

Generates a **phase-wise roadmap** based on:

* Weak topics
* Topic exposure gaps
* Difficulty imbalance
* Solving patterns

Includes curated resources such as:

* NeetCode
* Striver DSA
* LeetCode topic practice

---

### 📉 Interactive Visualizations

* Difficulty Distribution Chart
* Topic Radar Chart
* Analytics Dashboard

---

## 🛠️ Tech Stack

| Layer      | Technology                      |
| ---------- | ------------------------------- |
| Frontend   | HTML, CSS, JavaScript, Chart.js |
| Backend    | Java, Spring Boot               |
| Database   | SQLite                          |
| Build Tool | Maven                           |
| API        | LeetCode GraphQL API            |


---

## 🧩 How It Works

### 1️⃣ User Authentication

Users sign up using:

* Name
* Email
* Password
* LeetCode Username

---

### 2️⃣ LeetCode Data Fetching

PathForge fetches real user statistics using the **LeetCode GraphQL API**.

---

### 3️⃣ Analytics Engine

The system performs:

#### Topic Analysis

Detects weak, moderate, and strong problem-solving areas.

#### Consistency Analysis

Measures streaks and coding regularity.

#### Readiness Calculation

Combines:

```txt
topic mastery
consistency
contest performance
difficulty balance
```

to estimate interview preparedness.

---

### 4️⃣ Personalized Roadmap Generation

Creates:

* Weekly learning phases
* Topic-focused goals
* Practice recommendations
* Curated resources

---
