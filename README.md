<img width="1152" height="864" alt="Ms Paint Java" src="https://github.com/user-attachments/assets/2db4f034-0d31-4325-bbee-e2f5b72310e5" />
# MS Paint App – Java

A desktop-based drawing application developed in Java using Swing and AWT.

## Overview

This project implements a simple graphical painting application that allows users to create, manipulate, and customize geometric shapes through an interactive graphical interface.

## Features

- Draw geometric shapes:
  - Circle
  - Square
  - Rectangle
  - Oval
  - Line
  - Triangle
  - Polygon
- Move existing shapes.
- Resize selected shapes.
- Delete shapes.
- Fill shapes with color.
- Interactive mouse-based drawing and editing.

## Technologies

- Java
- Java Swing
- Java AWT
- Object-Oriented Programming

## OOP Concepts

The project demonstrates:
- Abstraction through an abstract Shape class.
- Inheritance through specialized shape classes.
- Polymorphism through method overriding.
- Encapsulation of shape properties and behavior.
- Event-driven programming through mouse listeners.

## Project Structure

```text
MS-Paint-App-Java/
├── src/
│   └── paint/
│       ├── Main.java
│       ├── PaintPanel.java
│       ├── Shape.java
│       ├── Circle.java
│       ├── Rectangle.java
│       ├── Square.java
│       ├── Oval.java
│       ├── Line.java
│       ├── Triangle.java
│       ├── Polygon.java
│       ├── Point.java
│       ├── ShapeType.java
│       └── ActionTypes.java
└── README.md
```

## Running the Application

Make sure Java JDK is installed.

Compile and run from the project root:

```bash
javac -d out src/paint/*.java
java -cp out paint.Main
