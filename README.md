# One Piece Stack Maze Solver

A Java Swing maze game that uses a **Stack (`java.util.Stack`)** to navigate **Luffy** to the **Treasure**.

## Features
* **2D Array Map Loading:** Reads maze dimensions, start/finish coordinates, and walls (`0`) / open paths (`1`) from `.txt` files.
* **Stack Backtracking Solver:** Uses Last-In, First-Out (LIFO) to detect dead ends and trace the open winning route.
* **Manual & Auto-Solve Modes:** Play manually with keyboard **Arrow Keys** or click **Auto-Solve (Stack)** to watch Luffy walk thru winning path.
* **Custom 2D Graphics:** Renders Luffy and the Treasure using Java `Graphics2D`.

## Project Structure
* `MazeGUI.java` – Main entry point, Swing UI, keyboard controls, and walking animation.
* `MazeSolver.java` – Stack-based pathfinding and back-trace route reconstruction.
* `MazeData.java` – File parser and grid boundary validation.
* `LuffyIcon.java` & `TreasureIcon.java` – Custom 2D Swing icons.
* `maze.txt`, `maze1.txt`, `maze2.txt` – Sample test mazes.
