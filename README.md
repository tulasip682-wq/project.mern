# 🎲 Ludo Game Project (Java)

This repository contains three versions of a console-based **Ludo Game** developed in Java. Each version demonstrates the gradual implementation of Java programming concepts, starting from basic programming to Object-Oriented Programming and Exception Handling.

The project also includes a simple `index.html` file for GitHub Pages.

---

## 📁 Project Structure

```
projects.mern/
│── Ludo1.java
│── Ludo2.java
│── Ludo3.java
│── index.html
└── README.md
```

---

# Project Overview

The objective of this project is to simulate a simple multiplayer Ludo game in the Java console.

Features included:

- 2–4 player support
- Random dice rolling
- Player movement
- Win condition
- Kill (capture) rule
- Object-Oriented Programming
- Exception Handling

---

# Version 1 – Ludo1

## Concepts Used

- Variables
- Arrays
- Loops
- Conditional Statements
- Scanner Class
- Random Class

## Features

- Supports 2–4 players
- Enter player names
- Random dice roll (1–6)
- Players move towards goal position (30)
- Player cannot move beyond goal
- First player to reach 30 wins

---

# Version 2 – Ludo2

## Additional Concepts

- Classes and Objects
- Encapsulation
- Inheritance
- Abstract Class
- Method Creation

## Classes

### Player

Stores

- Player name
- Current position

Methods

- getName()
- getPosition()
- move()
- reset()

---

### Dice (Abstract Class)

Defines

```java
roll()
```

---

### NormalDice

Implements

```java
roll()
```

Returns a random number between 1 and 6.

---

### Game

Stores

```java
goal = 30
```

---

### LudoGame

Controls the complete gameplay.

Features

- Dice rolling
- Player movement
- Kill rule
- Win checking

---

## Extra Feature

### Kill Rule

If two players land on the same position,

- Existing player returns to position 0.
- Current player remains on the square.

---

# Version 3 – Ludo3

## Additional Concepts

- Exception Handling
- Custom Exceptions

### Custom Exceptions

#### InvalidPlayerCountException

Thrown when player count is not between 2 and 4.

#### InvalidNameException

Thrown when player name is empty.

---

## Exception Handling

Handles

- Invalid player count
- Empty player names
- Wrong input type
- Unexpected errors

---

# Game Rules

- Minimum players: **2**
- Maximum players: **4**
- Goal position: **30**
- Dice values: **1–6**
- Players cannot move beyond 30.
- Landing on another player's position sends that player back to the start.
- First player to reach exactly 30 wins.

---

# Technologies Used

- Java
- Object-Oriented Programming
- Exception Handling
- HTML

---

# How to Run

## Compile

```bash
javac Ludo1.java
javac Ludo2.java
javac Ludo3.java
```

## Run

```bash
java Ludo1
```

or

```bash
java Ludo2
```

or

```bash
java Ludo3
```

---

# GitHub Pages

The repository also contains a simple `index.html` file.

After enabling GitHub Pages, the homepage displays:

> Welcome to my GitHub Pages site!

---

# Learning Outcomes

Through this project, the following Java concepts were practiced:

- Java Basics
- Arrays
- Loops
- Conditional Statements
- Scanner Class
- Random Class
- Classes and Objects
- Constructors
- Encapsulation
- Inheritance
- Abstract Classes
- Method Overriding
- Exception Handling
- Custom Exceptions
- Console-based Game Development

---

# Future Improvements

Possible enhancements include:

- Graphical User Interface (GUI)
- Multiple tokens per player
- Safe zones
- Home path
- Dice animation
- Save and load game
- Multiplayer over a network

---

## Author

**Tulasi Priya G**

Bachelor of Computer Science with Data Analytics

KPR College of Arts Science and Research
