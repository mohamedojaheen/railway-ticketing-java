# Railway Ticketing

**A Java object-oriented train booking system with a Swing window, fare discounts and QR-code tickets.**

[![Build](https://github.com/mohamedojaheen/railway-ticketing-java/actions/workflows/ci.yml/badge.svg)](https://github.com/mohamedojaheen/railway-ticketing-java/actions/workflows/ci.yml) ![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white) ![Swing](https://img.shields.io/badge/Swing-5382A1) ![ZXing and QRGen](https://img.shields.io/badge/ZXing%20and%20QRGen-000000)

## Features

- Booking form: passenger details, class, date and destination
- Three travel classes with their own services
- Discounts for pensioners, passengers over 70 and frequent "golden" travellers
- Each ticket saved as a QR code and a text file
- Engine maintenance reminders

## Fares

| Class | Base price | On board |
|---|---|---|
| First | $300 | Wi-Fi, meals, drinks, screens |
| Second | $200 | Wi-Fi, meals, drinks |
| Third | $100 | Meals, drinks |

| Passenger | Discount |
|---|---|
| Pensioner | 20% |
| Over 70 | 50% |
| Pensioner over 70 | 70% |

**Golden** status needs more than 100,000 km or more than 50 journeys, and adds further discounts for the preferred station, with a free ticket on the passenger's birthday.

## Design

```mermaid
classDiagram
    clients <|-- golden_clients
    golden_clients ..|> golden_client_Interface
    ticket ..|> ticketInterface
    train ..|> trainInterface
    engine ..|> engine_Interface
    ticket --> clients
    train --> engine
    train --> ticket
    Main --> ticket
    Main --> QRCode_File
    Main --> PopupFrame
```

| Class | Responsibility |
|---|---|
| `Main` | Swing form and booking action |
| `clients`, `golden_clients` | Passenger data and loyalty rules |
| `ticket`, `journey` | Fare, class, route and date |
| `train`, `engine` | Services per class, maintenance |
| `QRCode_File`, `PopupFrame` | Ticket export and on-screen output |
| `TestRun` | Console walkthrough with placeholder passengers |

The project exercises inheritance, interfaces, encapsulation, composition and file output.

## Run it

Put these from Maven Central in `lib/`: `com.google.zxing:core:3.3.1`, `com.google.zxing:javase:3.3.1`, `net.glxn:qrgen:1.2`.

```bash
git clone https://github.com/mohamedojaheen/railway-ticketing-java.git
cd railway-ticketing-java
javac -cp "lib/*" -d out src/*.java
java -cp "out:lib/*" Main        # Windows: java -cp "out;lib/*" Main
```

## Known issues

- Two `switch` statements lack `break`, so golden fares and travel distance fall through to the last case.
- The window does not evaluate golden status; that logic runs in the console walkthrough.
- Next: fix the above, use enums for class and destination, and add unit tests.
