# sudoku-java
Build a console based sudoku game in Java with move validation
# Sudoku Game in Java
A console-based Sudoku game built with core Java and object-oriented design.
## Features
- 9x9 board display with 3x3 box separators
- Move validation (row, column and 3x3 box rules)
- Fixed puzzle cells that can't be overwritten
- Win detection when the board is completed
- Input error handling
## Project Structure
- `Board.java` : board state, move validation, win check
- `Main.java` : game loop and user input
## How to Run
1. Install JDK 17 or later
2. Compile: `javac Board.java Main.java`
3. Run: `java Main`
4. Enter moves as `row col value` (for example `1 3 4`). Use value `0` to clear a cell and `q` to quit.
## Concepts Used
2D arrays, encapsulation, methods, exception handling, loops
