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

**Golden** status needs more than 100,000 km or more than 50 journeys. Golden passengers get 20% off, more at their preferred station, and a free ticket on their birthday. The booking window and the console walkthrough apply the same rules.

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
javac -cp "lib/*" -d out src/*.java test/*.java
java -cp "out:lib/*" Main        # Windows: use ; instead of : in the classpath
java -cp "out:lib/*" FareTest    # fare rules
```

## Tests

`test/FareTest.java` checks every class price, each discount, the three golden cases and the distance for each destination. GitHub Actions runs it on every push.

## Fixed in this version

| Fault | Effect before |
|---|---|
| Discounts applied to a price that was never set | The booking window always showed $0 |
| `switch` statements without `break` | Every golden fare became $100 and every distance Berlin's |
| Golden status only set by console prompts | The window never applied loyalty fares |
| Reset methods assigned the old value over the input | Corrections were ignored |
| Non-numeric input in the form | Unhandled exception |

## Next steps

Enums for class and destination, and separating fare logic from input and output.
