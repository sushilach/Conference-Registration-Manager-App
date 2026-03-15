# Conference Registration App

A JavaFX desktop application that calculates conference registration fees based on a user's selected options.

**Course:** Advanced Object-Oriented Programming  
**Semester:** Spring 2024  
**Author:** Sushil Acharya

---

## Overview

This application provides a graphical interface for registering attendees at a conference. Users can enter their personal information, choose a registration type, opt into an opening night dinner, and select from a list of optional workshops. The app then calculates and displays the total cost.

## Features

- Name and email input validation
- Two registration types: **General ($795.00)** and **Student ($395.00)**
- Optional **Opening Night Dinner** add-on ($50.00)
- Multiple workshop selection loaded dynamically from a data file
- Real-time total cost calculation
- Clear form button to reset all fields

## Available Workshops

| Workshop | Price |
|---|---|
| Introduction to E-commerce | $295.00 |
| The Future of the Web | $195.00 |
| Advanced Java Programming | $395.00 |
| Network Security | $495.00 |

## Project Structure

```
FirstJavaFXProject/
├── src/
│   ├── ConferenceRegistrationApp.java   # Main application source
│   └── Workshops.txt                    # Workshop data (name, price)
├── bin/                                 # Compiled .class files
└── lib/                                 # External dependencies
```

## Requirements

- Java JDK 11 or later (tested with JDK 21)
- [JavaFX SDK 22+](https://openjfx.io/)

## How to Run

### Compile

```bash
javac --module-path "<path-to-javafx>/lib" \
      --add-modules javafx.controls,javafx.fxml \
      -d bin src/ConferenceRegistrationApp.java
```

### Copy data file

```bash
cp src/Workshops.txt bin/Workshops.txt
```

### Run

```bash
java --module-path "<path-to-javafx>/lib" \
     --add-modules javafx.controls,javafx.fxml \
     -cp bin ConferenceRegistrationApp
```

> On Windows with JavaFX 22 installed at `C:\Program Files\Java\javafx-sdk-22.0.1`, replace `<path-to-javafx>` with that path.

## Notes

- The workshop list is read from `Workshops.txt` at runtime via the classpath. Ensure it is present in the same directory as the compiled classes (`bin/`).
- A warning dialog is shown if the user attempts to calculate cost without entering a name or selecting a registration type.

