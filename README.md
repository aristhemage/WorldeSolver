# Wordle Solver

A Java-based Wordle Solver designed to help players find the next guess based on previous results. This project was created to strengthen my Java programming skills, practice GUI development, and serve as a portfolio piece demonstrating problem-solving and algorithm design.

## Features

* Enter Wordle guesses directly into the application.
* Mark each letter as:

  * Correct position (Green)
  * Wrong position (Yellow)
  * Not in the word (Gray)
* Automatically filters the remaining possible words based on all previous information.
* Generates suggested guesses from the remaining valid solutions.
* Interactive graphical user interface built with Java Swing.
* Real-time updates as new guesses and feedback are entered.

## How It Works

The solver maintains a list of all valid Wordle words. After each guess, the user enters the feedback received from Wordle.

The program then:

1. Eliminates words that violate known constraints.
2. Tracks letters that must exist in the solution.
3. Tracks letters that cannot exist in the solution.
4. Verifies letter positions based on green and yellow feedback.
5. Displays all remaining valid candidate words.

Pressing the **Solve** button recalculates the possible solutions and provides updated suggestions based on the information currently available.

## Technologies Used

* Java
* Java Swing
* Object-Oriented Programming
* Collections Framework
* Event-Driven GUI Programming

## Motivation

I created this project to:

* Improve my Java development skills.
* Gain additional experience with GUI programming.
* Practice implementing filtering and constraint-solving algorithms.
* Build a portfolio project that demonstrates software engineering fundamentals and problem-solving ability.

## Future Improvements

* Calculate statistically optimal guesses instead of simply listing valid solutions.
* Add support for custom word lists.
* Display letter frequency analysis.
* Add a dark mode interface.
* Export and import game states.

## Running the Project

1. Clone the repository.
2. Open the project in your preferred Java IDE.
3. Build and run the application.
4. Enter your Wordle guesses and feedback.
5. Press **Solve** to generate possible solutions.

## What I Learned

Through this project, I gained experience with:

* Java Swing GUI development
* Event handling and user interaction
* Data filtering algorithms
* Managing and processing large word lists
* Object-oriented software design
* Debugging and testing Java applications

---

This project was developed as a personal learning experience and portfolio project while studying Computer Science and Software Engineering.
