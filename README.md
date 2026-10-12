# Ewaluacja

A Java project for training a binary perceptron and evaluating its classification results. The program reads training and test data from text files, trains the model and calculates evaluation metrics.

## Features

- Read datasets from `.data` files.
- Convert class labels to binary values.
- Train the perceptron for a specified number of epochs.
- Configure the learning parameters `alpha` and `beta`.
- Generate predictions for the test set.
- Report accuracy, precision, recall and F-measure.

## Tech Stack

- Java
- Java standard library
- IntelliJ IDEA project structure (`mpp3.iml`)

## Getting Started

Requirements:

- A JDK
- A Java development environment, such as IntelliJ IDEA, or command-line compilation tools

Before running the program, update the hardcoded dataset path in `ReadData.java` as described in the Data section below.

From the repository root:

```bash
cd mpp3/src
javac *.java
java Main
```

The program prompts for:

- The training filename
- The test filename
- The value of `alpha`
- The value of `beta`
- The number of epochs

## Data

The repository includes the following datasets:

```text
iris.train.data
iris.test.data
perceptron.data
perceptron.test.data
```

The current implementation of `ReadData.java` uses this hardcoded local directory:

```text
/Users/karo/Desktop/Ćwiczenia 2 - Perceptron/
```

Change this path to the directory containing your dataset files, or place the files at the expected location.

## Project Structure

```text
Ewaluacja/
├── mpp3/src/
│   ├── Evaluator.java
│   ├── LinAlg.java
│   ├── Main.java
│   ├── Perceptron.java
│   ├── ReadData.java
│   └── Teacher.java
├── iris.train.data
├── iris.test.data
├── perceptron.data
└── perceptron.test.data
```

## Notes

The project does not use external libraries. Automated tests are not included.
