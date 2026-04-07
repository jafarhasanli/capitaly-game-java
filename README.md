# Capitaly Game (Java)


---

## Preview

### Output
![output](output.png)

![test](tests.png)


---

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

```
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
│   ├── test/testPackage/BoardTest.java, ExceptionTest.java, FieldExceptionTest.java, FieldTest.java, GameIntegrationTest.java, PlayerTest.java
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
└── README.md, .gitignore
```

---

## Main Classes

### `Board`

Stores the fields and players and supports board movement.

### `Player` (abstract)

Base class for all players. Handles money, ownership, and shared game logic.

### `GreedyPlayer`

Always buys if possible.

### `CarefulPlayer`

Buys only if the cost is at most half of current balance.

### `TacticalPlayer`

Skips every second possible purchase.

### `Field` (abstract)

Base class for all board fields.

### `PropertyField`

Represents purchasable properties and rent logic.

### `ServiceField`

Represents fixed bank payments.

### `LuckyField`

Represents bonus rewards.

### `Game`

Loads configuration, runs the game loop, processes player turns, and determines the winner.

### `CapitalyGame`

Program entry point.

### `InvalidGameConfigException`

Handles invalid configuration input.

---

## How to Run

This project was created in **NetBeans** and uses a standard Java project structure.

### Option 1: Run in NetBeans

1. Open the `CapitalyGame` project in NetBeans
2. Build and run the project
3. Make sure the required input files are present

### Option 2: Run from command line

Compile from the `src` folder or use the NetBeans project build system.

If using `javac`, an example approach is:

```
javac capitalygame/*.java
java capitalygame.CapitalyGame
```

Depending on how the main class reads the config files, make sure the input files are in the expected working directory.

---

## Sample Scenarios

The repository contains multiple sample configurations:

* `game_config1.txt`
* `game_config2.txt`
* `game_config3.txt`
* `game_config4.txt`
* `game_config5.txt`

and corresponding dice files such as:

* `dice_rolls1.txt`
* `dice_rolls2.txt`
* `dice_rolls3.txt`
* `dice_rolls5.txt`

These were used to test the game logic and verify expected outcomes.

---

## Testing

### White-box Testing

Internal logic paths of:

* player strategies
* purchase decisions
* property ownership handling
* bankruptcy cases

were tested to verify correct behavior.

### Black-box Testing

Complete game simulations were tested with different input files to verify correct outputs without relying on internal implementation details.

---

## Documentation

This repository also includes:

* **documentation.pdf** — assignment description, UML, method descriptions, testing notes
* **documentation.docx** — editable version of the documentation
* **Capitaly_game.drawio** — board/design diagram source file

---

## Concepts Demonstrated

This project demonstrates:

* object-oriented programming
* inheritance and polymorphism
* abstract classes
* strategy-based player behavior
* file parsing
* exception handling
* board game simulation
* modular Java project structure

---

## Author

Jafar Hasanli
Computer Science Student
Eötvös Loránd University (ELTE)