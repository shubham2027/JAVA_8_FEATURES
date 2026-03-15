# Java 8 Features Practice

This repository contains small, focused Java programs to practice core Java 8 concepts.

## Topics Covered

- Lambda expressions
- Functional interfaces
- Stream API
- Common stream operations: `filter`, `map`, `reduce`, `distinct`, `sorted`, `groupingBy`, `partitioningBy`

## Project Structure

```text
JAVA 8 FEATURES/
|- Lambda/
|  |- array.java
|  |- Lambda.java
|  |- Lambda2.java
|- Stream/
|  |- counting.java
|  |- example1.java
|  |- FindingInteger.java
|  |- Frequency.java
|  |- map.java
|  |- MinMax.java
|  |- OddEven.java
|  |- reduce.java
|  |- RemoveDuplicate.java
|  |- Reverse.java
|  |- SumAverage.java
|- notes.js
```

## Prerequisites

- JDK 8 or higher
- Command Prompt or PowerShell

Check Java version:

```powershell
java -version
javac -version
```

## How To Run

These files do not use package declarations, so compile and run from inside the folder that contains the `.java` file.

### Run Lambda examples

```powershell
cd Lambda
javac *.java
java Lambda
java Lambda2
java array
```

### Run Stream examples

```powershell
cd ..\Stream
javac *.java
java example1
java map
java reduce
java counting
java FindingInteger
java Frequency
java MinMax
java OddEven
java RemoveDuplicate
java Reverse
java SumAverage
```

## File Overview

### Lambda folder

- `Lambda.java`: Defines a functional interface and uses lambda expressions for arithmetic operations.
- `Lambda2.java`: Uses a lambda to create and run a `Runnable`.
- `array.java`: Prints and sorts a string list using `forEach`, lambda comparator, and `Collections.sort`.

### Stream folder

- `example1.java`: Filters names starting with a specific character using loop vs Stream API.
- `map.java`: Transforms list values with `map` (uppercase conversion).
- `reduce.java`: Sums numbers using `reduce` and compares with loop-based sum.
- `counting.java`: Counts item frequency with `groupingBy(..., counting())` and compares with `HashMap`.
- `FindingInteger.java`: Filters integers divisible by 5.
- `Frequency.java`: Counts character frequency in a string using streams.
- `MinMax.java`: Finds minimum and maximum values from a list.
- `OddEven.java`: Splits numbers into odd/even groups using `partitioningBy`.
- `RemoveDuplicate.java`: Removes duplicates using `distinct` and compares with manual approach.
- `Reverse.java`: Sorts list in natural and reverse order.
- `SumAverage.java`: Computes sum and average from an array using stream operations.

## Notes

- `notes.js` is a theory reference file containing Java 8 concept notes.
- Class names in this repo intentionally match the file names used for practice.

## Learning Goal

<<<<<<< HEAD
Use this repository as a quick revision set: open one file, run it, modify input data, and observe how output changes with each Java 8 feature.
=======
Use this repository as a quick revision set: open one file, run it, modify input data, and observe how output changes with each Java 8 feature.
>>>>>>> d25bbbb (added practice files)
