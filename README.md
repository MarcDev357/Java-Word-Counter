
# Java Word Counter

## Overview

A Java console application that counts the number of words
in a string while ignoring extra spaces between words.

This project was developed for the CSC262 Java Programming
Module 3 assignment at National University.

## Features

- Accepts user input through the console.
- Counts words using custom Java methods.
- Handles multiple spaces between words.
- Handles leading and trailing spaces.
- Handles empty strings and strings containing only spaces.
- Uses Javadoc comments for method documentation.

## Technologies Used

- Java
- GitHub
- GitHub Codespaces
- Visual Studio Code
- Git

## Methods

| Method | Description |
|---|---|
| nextSpacePosition() | Finds the next space in a string. |
| nextNonSpacePosition() | Finds the next non-space character. |
| countWords() | Counts the total number of words. |

## How to Run

Compile the program:

    javac WordCounter.java

Run the program:

    java WordCounter

## Sample Output

    Word Counter
    Enter a string: Mary had a little lamb
    Word count: 5

## Test Results

| Input | Expected | Actual |
|---|---:|---:|
| Normal sentence | 5 | 5 |
| Extra spaces | 5 | 5 |
| Single word | 1 | 1 |
| Leading and trailing spaces | 2 | 2 |
| Empty string | 0 | 0 |
| Only spaces | 0 | 0 |

All six test cases passed successfully.

## Concepts Practiced

- Method decomposition
- Method parameters and return values
- String manipulation
- For loops
- While loops
- Conditional statements
- User input with Scanner
- Code reusability
- Edge case testing
- Version control

## Author

Marcus Wiggs

Computer Science Student | National University
