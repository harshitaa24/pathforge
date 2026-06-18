# 🚀 PathForge

> **Know your coding gaps. Improve them strategically.**

PathForge is a **multi-platform coding analytics platform** that analyzes coding profiles from **LeetCode** and **GeeksforGeeks** to provide personalized insights into topic strengths, coding consistency, interview readiness, and structured learning roadmaps.

Instead of generic advice, PathForge evaluates a user's actual coding history and recommends exactly **what to improve** and **how to improve it**.

## ✨ Features

### 🔐 Authentication

- Secure Signup & Login
- Session-based Authentication
- Platform Selection (LeetCode / GeeksforGeeks)

### 📊 Coding Profile Analytics

#### 🟠 LeetCode

- GraphQL API Integration
- Total Problems Solved
- Difficulty Distribution
- Contest Rating
- Submission Calendar
- Topic-wise Problem Analysis

#### 🟢 GeeksforGeeks

- Profile Analysis
- Difficulty Distribution
- Submission Activity
- Current Coding Streak
- Primary Programming Language
- Intelligent Topic Mapping

### 🧠 Smart Topic Intelligence

Automatically classifies topics into:

- 🔴 Weak Topics
- 🟡 Moderate Topics
- 🟢 Strong Topics

using topic-wise problem-solving analysis.

### 📈 Interview Readiness Score

Generates a personalized readiness score using:

- Topic Mastery
- Coding Consistency
- Difficulty Balance
- Contest Performance (LeetCode)

### 🔥 Consistency Tracking

Tracks:

- Coding Streak
- Active Coding Days
- Submission Activity
- Consistency Score

### 🛣️ Personalized Learning Roadmap

Generates a structured roadmap tailored to each user.

Each roadmap phase includes:

- 🎯 Learning Goals
- 🤔 Reason for Recommendation
- 📚 Curated Learning Resources
- 📈 Progressive Learning Plan

### 📉 Interactive Dashboard

- Difficulty Distribution Chart
- Topic Coverage Radar Chart
- Coding Analytics Dashboard

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|------------|
| **Frontend** | HTML, CSS, JavaScript, Chart.js |
| **Backend** | Java, Spring Boot |
| **Database** | SQLite |
| **Build Tool** | Maven |
| **APIs** | LeetCode GraphQL API |
| **Data Source** | GeeksforGeeks Profile Integration |

---

## 🧩 How It Works

### 1. User Authentication

Users register with:

- Name
- Email
- Password
- Coding Username
- Preferred Platform

### 2. Profile Data Collection

Depending on the selected platform, PathForge fetches coding statistics from:

- LeetCode GraphQL API
- GeeksforGeeks Profile Data

### 3. Analytics Engine

The analytics engine performs:

- 📌 Topic Analysis
- 📌 Coding Consistency Analysis
- 📌 Interview Readiness Calculation

to identify learning gaps and measure coding progress.

### 4. Personalized Roadmap Generation

Creates a structured learning roadmap based on:

- Weak Topics
- Topic Exposure
- Difficulty Balance
- Coding Patterns

Each roadmap phase includes learning goals and recommended resources.

---

## 📂 Project Structure

```text
PathForge
│
├── backend
│   ├── analytics
│   ├── auth
│   ├── gfg
│   ├── leetcode
│   ├── recommendation
│   ├── ml
│   └── user
│
├── frontend
│   ├── css
│   ├── js
│   └── *.html
│
└── README.md
```

---

## 🚀 Future Improvements

- 🤖 AI-powered Problem Recommendations
- 📅 Daily Coding Planner
- 📈 Progress Tracking & Analytics History
- 🏢 Company-specific Interview Preparation
- 🏆 Coding Leaderboards
- 💻 Support for Codeforces, CodeChef & HackerRank

---
