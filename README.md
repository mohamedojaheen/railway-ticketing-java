# Railway Ticketing

**A Java Swing desktop app for booking train tickets, with loyalty discounts and QR-code tickets.**

[![Build](https://github.com/mohamedojaheen/railway-ticketing-java/actions/workflows/ci.yml/badge.svg)](https://github.com/mohamedojaheen/railway-ticketing-java/actions/workflows/ci.yml) ![Java](https://img.shields.io/badge/Java-Swing-ED8B00?logo=openjdk&logoColor=white)
![ZXing](https://img.shields.io/badge/QR-ZXing%20%2B%20QRGen-000000)

## Features

- Passenger details with pensioner status
- Travel class, date and destination selection
- Discounts for frequent "golden" passengers
- Ticket saved as a QR code image and a text file
- Train and engine maintenance checks

## Design

| Interface | Implementation |
|---|---|
| `ticketInterface` | `ticket` |
| `trainInterface` | `train` |
| `engine_Interface` | `engine` |
| `golden_client_Interface` | `golden_clients`, extending `clients` |

`Main` builds the window, and `TestRun` is a console walkthrough with placeholder passengers.

## Run it

Download these from Maven Central into `lib/`:

- `com.google.zxing:core:3.3.1`
- `com.google.zxing:javase:3.3.1`
- `net.glxn:qrgen:1.2`

```bash
javac -cp "lib/*" -d out src/*.java
java -cp "out:lib/*" Main      # Windows: java -cp "out;lib/*" Main
```
