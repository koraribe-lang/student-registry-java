# Student Registry Management System

## Overview

Inspired by my professional background in education,
this Java portfolio project demonstrates student
registration, data management, input validation,
and automated software testing.

## Features

- Registers students using unique identification codes.
- Prevents duplicate student registrations.
- Searches for students by ID.
- Removes registered students.
- Counts the total number of registered students.
- Validates mandatory information.
- Handles invalid and missing records.

## Technologies

- Java 21 (Eclipse Temurin JDK)
- Object-Oriented Programming (OOP)
- HashMap and Map collections
- Optional API
- Exception handling
- Automated software testing
- Data validation

## Project Structure

- StudentRegistry.java: Main application and tests.
- StudentRegistryTest.java: Additional automated regression tests.
- README.md: Project documentation.

## How to Compile

    javac StudentRegistry.java

## How to Run

    java StudentRegistry

## Run the tests

With a Java 21 JDK:

    javac StudentRegistry.java StudentRegistryTest.java
    java StudentRegistry
    java StudentRegistryTest

The original runner reports 12 checks. The regression suite reports 20
additional checks, including blank input, state after rejected writes,
duplicate preservation, hash collisions, and re-registration after removal.

## Input, output, and design

The registry stores an exact, case-sensitive ID and a non-blank name.
Adding `("Aa", "First Student")` and `("BB", "Second Student")` succeeds
even though the IDs share a Java string hash. A second add with ID `"Aa"`
returns `false` and preserves the first name. A lookup returns
`Optional.empty()` when an ID is absent. A missing removal returns `false`.

`HashMap` uses the ID hash to narrow the search and string equality to
distinguish keys. Lookup is typically O(1) with well-distributed hashes.
The registry uses O(n) space and is designed for single-threaded, in-memory use.

## Project Purpose

This educational portfolio project focuses on
student registration, object-oriented programming,
data management, input validation, and automated
software testing using synthetic student data.

Student records are stored in memory.
No external database is required.

## Portfolio Owner

**Karine Nadya Costa Ribeiro Silva**

- Systems Analysis and Development
- Python | Java | C++
- AI Training and Evaluation
- Education
- Brazil
