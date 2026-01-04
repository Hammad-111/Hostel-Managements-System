# ProHotel Executive System

Welcome to the ProHotel project. This is a complete Hotel Reservation System built entirely in Java, demonstrating professional software development practices.

## ABOUT THE PROJECT
I designed this application to demonstrate how a real-world booking system works. It features a modern, dark-themed Dashboard with live animations (Advanced Radar and Rotating Cube) to provide a premium user experience.

The main logical goal was to implement all four pillars of **Object-Oriented Programming (OOP)**:

1. Encapsulation
   Keeping guest data safe and private within classes.

2. Abstraction
   hiding the complex booking logic behind simple, easy-to-use buttons.

3. Inheritance
   Creating different Room types (Standard vs Deluxe) from a common parent class.

4. Polymorphism
   Calculating prices differently depending on the room type selected.

## KEY FEATURES
* Executive Dashboard: View total capacity, available rooms, and revenue at a glance.
* Smart Animations: Custom-coded visual components for a high-tech feel.
* SMS Simulation: Simulates sending an API request to notify users upon booking.
* Clean Architecture: Organized strictly into Model-View-Controller (MVC) layers.

## PREREQUISITES
You do not need to install any heavy software. You just need:

* Java Development Kit (JDK): Any version from 8 to 21.

No external libraries or heavy dependencies are required.

## HOW TO RUN
I have included a helper script to make running the project extremely easy.

### Option 1: The One-Click Script
Open your terminal in this folder and run:

```bash
./compile_and_run.sh
```

### Option 2: Manual Commands
If you want to compile it manually, use these commands:

1. Compile the code:
```bash
javac src/ui/MainDashboard.java src/ui/SplashScreen.java src/logic/*.java src/models/*.java -d bin
```

2. Run the application:
```bash
java -cp bin src.ui.MainDashboard
```

## PROJECT STRUCTURE
* src: All Source Code (UI, Logic, Models)
* bin: Compiled files (Auto-generated)

---
Dev: Muhammad Ali Zafar
