# LearningScala3WithCode

LearningScala3WithCode is a Scala 3 practice project built with sbt. The repository contains hands-on examples for learning Scala syntax, core language features, object-oriented programming, advanced Scala concepts, functional programming, and a producer-consumer pipeline example.

## Tech Stack

- Scala 3.3.6
- sbt 1.11.2
- JUnit Interface
- Scala Parallel Collections

## Project Structure

```text
LearningScala3WithCode/
├── build.sbt
├── project/
│   └── build.properties
└── src/
    └── main/
        └── scala/
            ├── AdvancedScala3/
            ├── Basics/
            ├── OOP/
            ├── ProducerCosumerPipeline/
            └── main.scala
```

## Project Overview

This project is organized as a practical Scala 3 learning codebase. Each package focuses on a different part of the language and contains small examples that demonstrate how Scala concepts work in code.

The project is mainly structured around the following areas:

- Scala basics
- Object-oriented programming
- Advanced Scala 3 features
- Functional programming examples
- Producer-consumer pipeline implementation

## Modules

### Basics

The `Basics` package contains examples for the fundamental concepts of Scala programming.

Covered topics include:

- Values and variables
- Data types
- Expressions
- Functions
- Default arguments
- Recursion
- String operations
- Call by value and call by name
- Variance

### OOP

The `OOP` package contains examples related to object-oriented programming in Scala.

Covered topics include:

- Classes and objects
- Constructors
- Method notation
- Inheritance
- Abstract classes
- Traits
- Case classes
- Enums
- Generics
- Anonymous classes
- Scala type hierarchy
- Pattern matching with object-oriented examples

### AdvancedScala3

The `AdvancedScala3` package contains examples for advanced Scala concepts and Scala 3 language features.

Covered topics include:

- Advanced pattern matching
- Functional programming examples
- Practice exercises
- Scala 3 recap examples
- Additional language features

### ProducerCosumerPipeline

The `ProducerCosumerPipeline` package contains producer-consumer pipeline examples using Scala and Java source files.

This module demonstrates how producer and consumer logic can be structured in a simple pipeline flow.

## Prerequisites

Make sure the following tools are installed before running the project:

- Java Development Kit
- sbt
- Scala-supported IDE or editor

## Getting Started

Clone the repository:

```bash
git clone https://github.com/MusabZafar/LearningScala3WithCode.git
```

Move into the project directory:

```bash
cd LearningScala3WithCode
```

Compile the project:

```bash
sbt compile
```

Run the project:

```bash
sbt run
```

## Running Specific Examples

To run a specific Scala object, use the `runMain` command with the package name and object name.

```bash
sbt "runMain packageName.ObjectName"
```

Example:

```bash
sbt "runMain Basics.Functions"
```

Example:

```bash
sbt "runMain OOP.OOBasics"
```

## Build Configuration

The project uses sbt for build and dependency management.

Main build settings:

```scala
ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.3.6"

lazy val root = (project in file("."))
  .settings(
    name := "learning Scala",
    libraryDependencies ++= Seq(
      "com.novocode" % "junit-interface" % "0.11" % Test,
      "org.scala-lang.modules" %% "scala-parallel-collections" % "1.0.3"
    )
  )
```

sbt version:

```properties
sbt.version = 1.11.2
```

## Useful Commands

Compile the project:

```bash
sbt compile
```

Run the project:

```bash
sbt run
```

Run tests:

```bash
sbt test
```

Clean compiled files:

```bash
sbt clean
```

Open sbt shell:

```bash
sbt
```

## Repository Purpose

The purpose of this repository is to provide a structured Scala 3 learning project with practical source code examples. It helps learners understand Scala concepts through implementation-focused examples instead of theory-only explanations.
