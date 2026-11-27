# Veo Scooter Budget & Route Logger
A Java command-line tool to log daily Veo scooter trips, calculate total transit spending, and rank your most frequent campus routes.

## The Problem
Riding Veo scooters around campus is convenient for getting between dorms and classes, but standard rates add up quickly. Manually combing through bank statements to track micro-transactions or figure out which campus routes drain your transit budget is very hard to do.

## How It Works
The program runs from the terminal and accepts command-line arguments log, total, routes. When you log a trip, it automatically grabs the current date and appends the entry to a local CSV file. When you request stats, it reads the CSV using Java File I/O to sum your spending or count route frequencies.

![System Diagram](docs/system_diagram.png)

## Tech Stack
- **Language:** Java (JDK 17+)
- **Libraries:** Standard Java Library like  java.io, java.time.LocalDate, java.util.HashMap
- **Data Storage:** Local CSV file

