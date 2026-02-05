# 👾 Pacman Swing Game – Java GUI

This project is the **adapted GUI version** of the original **console-based Pacman game**.  
It uses **Java Swing** to render the maze, Pacman, and ghosts with colors and animations, while preserving the same gameplay mechanics from the console version.

---

## ✨ Features

### 🎮 Gameplay
- Pacman moves with **arrow keys** (Up, Down, Left, Right).
- Ghosts move randomly across the maze.
- Eat food pellets (`.`) to increase score (+10 points each).
- Pacman starts with **3 lives**.
- **Win condition**: Eat all food pellets.  
- **Lose condition**: Collide with ghosts 3 times.

### 🖼️ GUI Highlights
- Maze rendered with **blue walls** and **white pellets**.
- Pacman drawn as a **yellow circle**.
- Ghosts drawn in **red, pink, cyan, and orange**.
- Real-time score, lives, and food count displayed at the bottom.

---

## 🛠️ Technologies Used
- **Java Swing** – GUI framework  
- **Java AWT** – Graphics and event handling  
- **Object-Oriented Programming** – Abstraction, inheritance, polymorphism  
- **Randomized AI** – Ghost movement logic  

---

## 📂 Project Structure
src/
- Walker.java - Abstract base class
- DirectedWalker.java - Pacman (controlled by player)
- RandomWalker.java - Ghosts (random movement)
- World.java - Game state and logic
- GamePanel.java - Swing panel rendering and input handling
- PacmanGUI.java - Main game frame

---

## 🚀 Getting Started

### Prerequisites
- Java JDK 8 or above  
- Any IDE IntelliJ


## 📌 Future Improvements
- Add smarter ghost AI (chasing Pacman).
- Implement power-ups (Pacman can eat ghosts).
- Add sound effects and animations.
- Save high scores to a file or database.  
