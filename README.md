# Server Resource Monitor

A Java-based server infrastructure management system built around classic OOP design patterns. The application processes structured input files to manage servers, resource groups, members, and real-time alert events.

---

## Features

- Register and manage servers with location, owner, and hardware specs
- Organize servers into **Resource Groups** identified by IP address
- Add/remove/find **members** (Operators and Admins) within resource groups
- Dispatch **alert events** to resource groups, which automatically notify all subscribed members
- Role-based user hierarchy: `User` → `Operator` → `Admin`
- Robust custom exception handling for invalid input

---

## Design Patterns Used

| Pattern | Where |
|---|---|
| **Builder** | `Server`, `Location` — constructs complex objects with optional fields |
| **Singleton** | `Database` — single shared in-memory data store across the application |
| **Observer** | `ResourceGroup` / `User` — members are notified automatically when a new alert is set |
| **Factory** | `UserFactory` — creates `Operator` or `Admin` instances based on role |

---

## Project Structure

```
src/
└── main/java/org/example/
    ├── Main.java               # Entry point, file parsing logic
    ├── Database.java           # Singleton in-memory store
    ├── Server.java             # Server entity with Builder
    ├── ServerStatus.java       # Enum: UP, DOWN, DEGRADED
    ├── Location.java           # Location entity with Builder
    ├── ResourceGroup.java      # Observer subject — holds members, dispatches alerts
    ├── Alert.java              # Alert entity
    ├── AlertType.java          # Enum: ANOMALY, ADVISORY
    ├── Severity.java           # Enum: LOW, MEDIUM, HIGH, CRITICAL
    ├── User.java               # Base observer
    ├── Operator.java           # Observer — prints info-level notifications
    ├── Admin.java              # Observer — prints high-priority notifications
    ├── UserFactory.java        # Factory for User creation
    ├── PathTypes.java          # Enum for CLI argument types
    ├── LocationException.java
    ├── MissingIpAddressException.java
    └── UserException.java
```

---

## Input Format

The application reads pipe-delimited (`|`) `.in` files and writes results to `.out` files. It supports three operation modes, passed as CLI arguments:

```
# Load servers only
java Main servers <path/to/servers>

# Load resource groups only
java Main groups <path/to/groups>

# Load all three in sequence
java Main listener <path/to/servers> <path/to/groups> <path/to/listeners>
```

### Supported Commands (per file type)

**Servers file:**
- `ADD SERVER` — registers a new server with IP, hostname, status, location, owner, and optional hardware specs

**Groups file:**
- `ADD GROUP` — creates a resource group for a given IP
- `FIND GROUP` — looks up a resource group by IP
- `REMOVE GROUP` — deletes a resource group
- `ADD MEMBER` — subscribes a user to a resource group
- `FIND MEMBER` — looks up a member within a group
- `REMOVE MEMBER` — unsubscribes a member

**Listeners file:**
- `ADD EVENT` — dispatches an alert to a resource group; all subscribed members are notified immediately

---

## Alert Notification Example

When an `ADD EVENT` command is processed, all members of the matching resource group receive a notification:

```
[OPERATOR INFO] John Doe ~ Department: DevOps | Message: High CPU usage detected
[ADMIN ALERT]   Jane Smith ~ SERVER: 192.168.1.1 | ALERT: High CPU usage detected | SEVERITY: CRITICAL
```

---

## Technologies

- **Language:** Java
- **Build:** Gradle
- **Concepts:** OOP, Design Patterns, File I/O, Custom Exceptions, Enums