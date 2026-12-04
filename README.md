# OOPS with Java – Lab Programs 8 to 12

Lab programs for **Object-Oriented Programming with Java (OOPS-JAVA)**, BMS College of Engineering.

**Author:** Punith C (1BF25CS196)

Each program is a small, menu-driven or console-based system that shows one core Java concept in action.

---

## 📋 Index

| Lab | Program | Main concept | Source file |
|:---:|---------|--------------|-------------|
| 8 | Bus Reservation System | Multithreading and Synchronization | `BusReservationSystem.java` |
| 9 | Online Examination Result System | Enum and Classes | `OnlineExaminationResultSystem.java` |
| 10 | Hospital Patient Record System | Generics | `HospitalPatientRecordSystem.java` |
| 11 | Bus Route Management System | LinkedList | `BusRouteManagementSystem.java` |
| 12 | College Placement Registration System | ArrayList, HashMap and Iterator | `CollegePlacementRegistrationSystem.java` |

---

## 📁 Repository structure

```
.
├── Lab-08-BusReservationSystem/
│   └── BusReservationSystem.java
├── Lab-09-OnlineExaminationResultSystem/
│   └── OnlineExaminationResultSystem.java
├── Lab-10-HospitalPatientRecordSystem/
│   └── HospitalPatientRecordSystem.java
├── Lab-11-BusRouteManagementSystem/
│   └── BusRouteManagementSystem.java
├── Lab-12-CollegePlacementRegistrationSystem/
│   └── CollegePlacementRegistrationSystem.java
├── LAB-89101112-OOPS-JAVA.docx   # Lab record with code/output screenshots
└── README.md
```

---

## ▶️ How to run

**Requirements:** JDK 8 or later.

```bash
cd Lab-08-BusReservationSystem
javac BusReservationSystem.java
java BusReservationSystem
```

Do the same for any other lab, using its folder and file name.

---

## 🧪 Programs

### Lab 8 – Bus Reservation System
**Concepts:** Threads, Runnable (lambda), `synchronized`, race condition, `CountDownLatch`, `Thread.sleep()`, `join()`

Two customers (threads) try to book the same seat at the same moment. A `CountDownLatch` releases both threads together.
- **Without synchronization:** both customers book seat 1, so the same seat is sold twice (race condition).
- **With synchronization:** only one customer books it; the other gets *"Seat 1 is already booked."*

### Lab 9 – Online Examination Result System
**Concepts:** `enum`, class and constructor, `this`, `Integer` wrapper, if–else-if, `Scanner`, input validation

Reads a student's USN, name and marks and prints a result sheet using `enum Result { PASS, FAIL, ABSENT }`.
- Marks `-1` → **ABSENT**
- Marks `≥ 40` → **PASS**
- Otherwise → **FAIL**
- Marks below `-1` or above `100` → *"Invalid Marks"*

### Lab 10 – Hospital Patient Record System
**Concepts:** Generic class `PatientRecord<T1, T2>`, type parameters, diamond operator `<>`, `BufferedReader`, `IOException`

One generic class stores a patient ID and the assigned doctor. The same class can work with different data types (for example `PatientRecord<String, String>` or `PatientRecord<Integer, String>`) without writing new code.

### Lab 11 – Bus Route Management System
**Concepts:** `LinkedList<String>`, do-while loop, switch-case, `addFirst()`, `addLast()`, `add(index, element)`, `remove()`, `indexOf()`

A menu-driven program to manage the stops on a bus route:

| Option | Action |
|:---:|--------|
| 1 | Add stop at beginning |
| 2 | Add stop at end |
| 3 | Add stop at position |
| 4 | Remove stop by name |
| 5 | Remove stop by position |
| 6 | Search stop |
| 7 | Display route |
| 0 | Exit |

### Lab 12 – College Placement Registration System
**Concepts:** `ArrayList<Student>`, `HashMap<String, Student>`, `Iterator`, class and constructor, switch-case, `Scanner`

Registers students for campus placements.
- `ArrayList` keeps the order of registration for display.
- `HashMap` (key = USN) gives fast search, duplicate checks and removal.
- `Iterator` is used to display all students.

| Option | Action |
|:---:|--------|
| 1 | Register student (rejects duplicate USN) |
| 2 | Search student by USN |
| 3 | Remove student (from both list and map) |
| 4 | Display all students |
| 0 | Exit |

---

## ✅ Test summary

| Lab | Compiled and ran | Result |
|:---:|:---:|--------|
| 8 | ✔ | Double booking without `synchronized`; single booking with it |
| 9 | ✔ | PASS, FAIL and ABSENT shown correctly |
| 10 | ✔ | Both patient records stored and printed correctly |
| 11 | ✔ | Add, display, search and remove work as expected |
| 12 | ✔ | Register, display, search and remove work as expected |

---

## 📄 Lab record

The full lab record (`LAB-89101112-OOPS-JAVA.docx`) has the aim, code screenshots, a simple explanation, output screenshots and a check of each program.
