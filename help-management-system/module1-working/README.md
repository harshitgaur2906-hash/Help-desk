
# Help & Management System — Module 1 (Working)

A beginner-level Java project with 3 classes that lets one computer
(Front Desk) collect visitor data and send it live to another computer
(Back Office) over a local network using Java Sockets.

No external libraries. Pure Java only.

---

## Project Structure

```
module1-working/
├── pom.xml
└── src/
    └── com/
        └── helpdesk/
            ├── Main.java           <- Entry point. Choose Front Desk or Back Office.
            ├── Visitor.java        <- The data class. Holds all visitor info + token.
            ├── FrontDeskApp.java   <- Computer 1. Takes input, sends data.
            └── BackOfficeApp.java  <- Computer 2. Waits and displays received data.
```

---

## The 3 Classes Explained Simply

### 1. Visitor.java  — "The Form"
Stores one visitor's details: name, phone, email, age, token number.
The keyword `implements Serializable` allows Java to send this object
over a network cable as if putting a form into an envelope.

### 2. FrontDeskApp.java  — "The Sender" (Computer 1)
- Asks the receptionist to type visitor details
- Generates a token number automatically (1, 2, 3...)
- Creates a Visitor object with all the data
- Connects to Computer 2 using a Socket and SENDS the Visitor

### 3. BackOfficeApp.java  — "The Receiver" (Computer 2)
- Opens a ServerSocket and WAITS for connections
- When Front Desk sends a visitor, it receives the object
- Displays all the visitor details on screen automatically

---

## How to Build

### With Maven (recommended)
```bash
cd module1-working
mvn package
```
This creates: `target/help-management.jar`

### Without Maven (manual compile)
```bash
cd module1-working
javac -d out src/com/helpdesk/*.java
```

---

## How to Run (Two Computers on Same Wi-Fi/LAN)

### Step 1 — Find Computer 2's IP address
On Computer 2, open a terminal and run:
- Windows : `ipconfig`   → look for "IPv4 Address" e.g. 192.168.1.5
- Linux   : `ip addr`    → look for "inet" e.g. 192.168.1.5
- Mac     : `ifconfig`   → look for "inet" e.g. 192.168.1.5

### Step 2 — Update the IP in FrontDeskApp.java
Open `FrontDeskApp.java` and change this line:
```java
private static final String BACK_OFFICE_IP = "localhost";
```
to:
```java
private static final String BACK_OFFICE_IP = "192.168.1.5"; // Computer 2's IP
```
Then rebuild with `mvn package`.

### Step 3 — Start Back Office FIRST (Computer 2)
```bash
java -jar help-management.jar
# Choose option [2] Back Office
```
You will see: `Waiting for visitors from Front Desk...`

### Step 4 — Start Front Desk (Computer 1)
```bash
java -jar help-management.jar
# Choose option [1] Front Desk
```
Enter visitor details. Every submission appears instantly on Computer 2.

---

## Testing on ONE Computer (same machine)
Leave `BACK_OFFICE_IP = "localhost"` as-is.
Open TWO terminal windows:
- Terminal 1 → run the jar → choose [2] Back Office
- Terminal 2 → run the jar → choose [1] Front Desk

---

## Java Concepts Used (Beginner Level)

| Concept             | File                  | What It Does                               |
|---------------------|-----------------------|--------------------------------------------|
| `class`             | Visitor.java          | Blueprint for storing visitor data         |
| `implements Serializable` | Visitor.java    | Allows objects to travel over network      |
| `Scanner`           | FrontDeskApp.java     | Reads keyboard input                       |
| `Socket`            | FrontDeskApp.java     | Connects to another computer               |
| `ObjectOutputStream`| FrontDeskApp.java     | Sends a Java object over the network       |
| `ServerSocket`      | BackOfficeApp.java    | Waits for incoming connections             |
| `accept()`          | BackOfficeApp.java    | Pauses until a connection arrives          |
| `ObjectInputStream` | BackOfficeApp.java    | Receives a Java object from the network    |
| `switch`            | Main.java             | Handles menu choices                       |
| `while(true)`       | BackOfficeApp.java    | Keeps receiving visitors indefinitely      |
