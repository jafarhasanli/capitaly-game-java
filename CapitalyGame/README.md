# Capitaly Game (Java)

## Overview

This project is a **Java implementation of a simplified Capitaly board game**.

The game simulates multiple players with different strategies moving on a cyclic board.  
Each field can be one of the following:

- **Property**
- **Service**
- **Lucky**

Players roll dice, move around the board, interact with fields, buy properties, build houses, pay rent, receive bonuses, and may go bankrupt. The game continues until a winner remains.

This project was developed as an academic programming assignment and demonstrates object-oriented design, inheritance, polymorphism, file-based configuration, and game simulation.

---

## Game Rules

### Initial State
- Every player starts with **10000** money.
- The board is cyclic, so after the last field, movement continues from the beginning.

### Field Types

#### Property Field
- A property can be bought for **1000**
- If a player lands on **their own property** later, they can build a house for **4000**
- If a player lands on a property owned by someone else:
  - they pay **500** rent if there is **no house**
  - they pay **2000** rent if there **is a house**

#### Service Field
- The player pays a fixed amount to the bank
- The amount is defined in the configuration file

#### Lucky Field
- The player receives money from the bank
- The amount is defined in the configuration file

---

## Player Strategies

### Greedy Player
Buys whenever possible if enough money is available.

### Careful Player
Buys only if the purchase cost is at most **half of the player's current money**.

### Tactical Player
Skips every second buying opportunity.

---

## Bankruptcy

If a player must pay but does not have enough money:

- the player goes bankrupt
- the player loses the game
- all owned properties become free again

---

## Input Files

The game reads its setup from text files.

### Configuration File
Defines:
- number of fields
- type of each field
- cost/bonus for service and lucky fields
- number of players
- player names and strategies

### Dice Roll File
Contains dice values used during the game.

This makes the program deterministic and easy to test.

---

## Project Structure

```text
capitaly-game-java
│
├── CapitalyGame/
│   ├── src/
│   │   └── capitalygame/
│   │       ├── Board.java
│   │       ├── CapitalyGame.java
│   │       ├── CarefulPlayer.java
│   │       ├── Field.java
│   │       ├── Game.java
│   │       ├── GreedyPlayer.java
│   │       ├── InvalidGameConfigException.java
│   │       ├── LuckyField.java
│   │       ├── Player.java
│   │       ├── PropertyField.java
│   │       ├── ServiceField.java
│   │       └── TacticalPlayer.java
│   ├── test/
│   ├── build.xml
│   ├── manifest.mf
│   ├── game_config1.txt
│   ├── game_config2.txt
│   ├── game_config3.txt
│   ├── game_config4.txt
│   ├── game_config5.txt
│   ├── dice_rolls1.txt
│   ├── dice_rolls2.txt
│   ├── dice_rolls3.txt
│   ├── dice_rolls5.txt
│
├── documentation.pdf
├── documentation.docx
├── Capitaly_game.drawio
└── README.md