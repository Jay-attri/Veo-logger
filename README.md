# Veo Scooter Budget & Route Logger
A Java command-line tool to log daily Veo scooter trips, calculate total transit spending, and rank your most frequent campus routes.

## The Problem
Riding Veo scooters around campus is convenient for getting between dorms and classes, but standard rates add up quickly. Manually combing through bank statements to track micro-transactions or figure out which campus routes drain your transit budget is very hard to do.

## How It Works
The program runs from the terminal and accepts command-line arguments log, total, routes. When you log a trip, it automatically grabs the current date and appends the entry to a local CSV file. When you request stats, it reads the CSV using Java File I/O to sum your spending or count route frequencies.

![System Diagram](docs/system_diagram.png)

## Video Walkthrough
[Watch the Video Walkthrough on YouTube](https://www.youtube.com/watch?v=Q_eSpwt-zc4)

## Tech Stack
- **Language:** Java
- **Libraries:** Standard Java Library like  java.io, java.time.LocalDate, java.util.HashMap
- **Data Storage:** Local CSV file

## Installation Guide

### 1. Check Java Installation
Make sure you have **Java Development Kit (JDK) 8 or higher** installed. Run the following in your terminal:
```bash
java -version
javac -version
```
If either command returns an error, download and install the latest JDK from [Adoptium](https://adoptium.net/) or [Oracle](https://www.oracle.com/java/technologies/downloads/).

### 2. Download the Project
```bash
git clone https://github.com/Jay-attri/Veo-logger.git
cd Veo-logger
```
### 3. Compile the Program
From the root `Veo-logger` directory, compile the Java source file:
```bash
javac src/VeoLogger.java
```

### 4. Verify Installation
Run the program without arguments to confirm it works:
```bash
java -cp src VeoLogger
```
If the setup succeeded, you will see the usage menu printed in your terminal.

## Usage
Always run these commands from the **root `Veo-logger` directory** (not from inside `src/`).

### 1. Log a Trip
```bash
java -cp src VeoLogger log <cost> "<Start> to <End>"
```

**Valid Examples:**
```bash
# Standard format with quotes
java -cp src VeoLogger log 3.50 "WALC to Corec"

# Without quotes (also supported)
java -cp src VeoLogger log 2.75 Dorm to Lawson

# Case-insensitive (automatically standardized to "WALC to COREC")
java -cp src VeoLogger log 4.00 "walc to corec"
```

**Invalid Examples (Will Be Rejected):**
```bash
# Missing "to" separator
java -cp src VeoLogger log 3.50 "WALC Corec"

# Including a dollar sign in the cost
java -cp src VeoLogger log $3.50 "WALC to Corec"

# Negative or non-numeric cost
java -cp src VeoLogger log -2.00 "WALC to Corec"
java -cp src VeoLogger log free "WALC to Corec"

# Missing start or end location
java -cp src VeoLogger log 3.50 "WALC to "
```

### 2. View Total Spending
```bash
java -cp src VeoLogger total
```
**Example Output:**
```text
Total spent: $10.25 across 3 trip(s)
```

### 3. View Most Frequent Routes
```bash
java -cp src VeoLogger routes
```
**Example Output:**
```text
Most Frequent Routes:
1. WALC to COREC (2 trips)
2. DORM to LAWSON (1 trip)
```
### 4. View Your Full CSV File
All logged trips are stored locally in `data/veo_logs.csv`. To print the entire CSV file directly in your terminal from the root `Veo-logger` directory:

* **macOS / Linux / Windows PowerShell:**
  ```bash
  cat data/veo_logs.csv
  ```
* **Windows Command Prompt:**
  ```cmd
  type data\veo_logs.csv
  ```

## Input Specifications & Rules
To avoid errors and keep your route stats accurate, follow these guidelines:

* **Run from the root directory:** Always execute `javac` and `java -cp src VeoLogger ...` from `Veo-logger/`. Running inside `src/` will cause a `ClassNotFoundException` or save logs to the wrong folder.
* **Cost format:** Enter a valid positive number **without** a dollar sign (use `3.50`, not `$3.50`). Negative numbers, `NaN`, or text will be rejected.
* **Route format:** Every route must include the word `to` surrounded by spaces (`<Start> to <End>`). Both a start and end location are required.
* **Quotes are optional:** You can wrap the route in quotes (`"WALC to Corec"`) or leave them out (`WALC to Corec`).
* **Case insensitivity:** Route names are automatically standardized to uppercase (`walc to corec` and `WALC to Corec` are both saved and counted as `WALC to COREC`).
* **Consistent naming:** Users are highly recommended to use code names for building (WALC, UNIV, COREC, ect.) since the program does not recognize the full form names of building and will show skewed data output.
* **No commas in routes:** Commas are automatically replaced with spaces to prevent breaking the CSV file structure.
