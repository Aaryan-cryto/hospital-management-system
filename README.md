# 🏥 Hospital Management System

A **console-based Hospital Management System** built in **Java 17** with **SQLite** as a capstone project for an Object-Oriented Programming course. This project demonstrates core OOP concepts through a practical, real-world application.

---

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [OOP Concepts Demonstrated](#oop-concepts-demonstrated)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Class Diagram](#class-diagram)
- [Prerequisites](#prerequisites)
- [How to Run Locally](#how-to-run-locally)
- [How to Run with Docker](#how-to-run-with-docker)
- [How to Push to GitHub](#how-to-push-to-github)
- [Menu Structure](#menu-structure)
- [Sample Output](#sample-output)
- [Database Schema](#database-schema)

---

## 📖 Project Overview

This HMS allows hospital staff to:
- **Register and manage patients** (CRUD operations)
- **Add and manage doctors** with specializations
- **Schedule, cancel, and complete appointments**
- **Generate and track bills** for completed appointments

All data is persisted in a lightweight **SQLite** database (single file, no server needed).

---

## 🎓 OOP Concepts Demonstrated

| # | Concept | Where It's Used |
|---|---------|-----------------|
| 1 | **Classes & Objects** | All entity classes (`Patient`, `Doctor`, `Appointment`, `Bill`) |
| 2 | **Encapsulation** | Private fields + public getters/setters in all model classes |
| 3 | **Inheritance** | `Patient extends Person`, `Doctor extends Person` |
| 4 | **Polymorphism** | `getRole()` overridden in Patient/Doctor, `toString()` overridden everywhere |
| 5 | **Abstraction** | `Person` is an abstract class with abstract method `getRole()` |
| 6 | **Static Members** | `Patient.getPatientCount()`, `Doctor.getDoctorCount()`, `InputValidator` utility methods, `Appointment` status constants |
| 7 | **Exception Handling** | Custom `HospitalException` used throughout services and DAOs |
| 8 | **Collections** | `ArrayList<Patient>`, `ArrayList<Doctor>`, `List<String>` for medical history |

---

## 🛠 Tech Stack

| Technology | Purpose |
|-----------|---------|
| Java 17 | Core programming language |
| Maven | Build tool and dependency management |
| SQLite (sqlite-jdbc) | Lightweight file-based database |
| Docker + Docker Compose | Containerization and deployment |

---

## 📁 Project Structure

```
hospital-management-system/
│
├── src/main/java/com/hms/
│   ├── Main.java                    # Application entry point
│   ├── model/                       # Entity classes (OOP models)
│   │   ├── Person.java              # Abstract base class
│   │   ├── Patient.java             # Patient entity (extends Person)
│   │   ├── Doctor.java              # Doctor entity (extends Person)
│   │   ├── Appointment.java         # Appointment entity
│   │   └── Bill.java                # Bill entity
│   ├── dao/                         # Data Access Objects (database layer)
│   │   ├── DatabaseConnection.java  # Singleton DB connection manager
│   │   ├── PatientDAO.java          # Patient CRUD operations
│   │   ├── DoctorDAO.java           # Doctor CRUD operations
│   │   ├── AppointmentDAO.java      # Appointment CRUD operations
│   │   └── BillDAO.java             # Bill CRUD operations
│   ├── service/                     # Business logic layer
│   │   ├── PatientService.java      # Patient business rules
│   │   ├── DoctorService.java       # Doctor business rules
│   │   ├── AppointmentService.java  # Appointment scheduling logic
│   │   └── BillingService.java      # Billing logic
│   ├── ui/                          # Console UI layer
│   │   ├── MainMenu.java            # Main menu controller
│   │   ├── PatientMenu.java         # Patient management menu
│   │   ├── DoctorMenu.java          # Doctor management menu
│   │   ├── AppointmentMenu.java     # Appointment management menu
│   │   └── BillingMenu.java         # Billing management menu
│   └── util/                        # Utility classes
│       ├── InputValidator.java      # Static input validation methods
│       ├── DateUtils.java           # Static date formatting utilities
│       └── HospitalException.java   # Custom checked exception
│
├── pom.xml                          # Maven build configuration
├── Dockerfile                       # Multi-stage Docker build
├── docker-compose.yml               # Docker Compose for easy deployment
├── .gitignore                       # Git ignore rules
└── README.md                        # This file
```

---

## 📐 Class Diagram

```
                    ┌──────────────────────┐
                    │   <<abstract>>        │
                    │      Person           │
                    ├──────────────────────┤
                    │ - id: int             │
                    │ - name: String        │
                    │ - age: int            │
                    │ - phone: String       │
                    │ - email: String       │
                    ├──────────────────────┤
                    │ + getRole(): String   │
                    │ + toString(): String  │
                    └──────────┬───────────┘
                               │
              ┌────────────────┴────────────────┐
              │                                 │
   ┌──────────┴──────────┐          ┌──────────┴──────────┐
   │      Patient         │          │       Doctor         │
   ├─────────────────────┤          ├─────────────────────┤
   │ - bloodGroup: String │          │ - specialization     │
   │ - medicalHistory     │          │ - available: boolean │
   │   : List<String>     │          ├─────────────────────┤
   ├─────────────────────┤          │ + getRole(): String  │
   │ + getRole(): String  │          │ + toggleAvailability │
   │ + addMedicalHistory  │          │ + getDoctorCount()   │
   │ + getPatientCount()  │          └──────────────────────┘
   └──────────────────────┘

   ┌──────────────────────┐          ┌──────────────────────┐
   │    Appointment        │          │        Bill           │
   ├──────────────────────┤          ├──────────────────────┤
   │ - patientId: int     │          │ - patientId: int     │
   │ - doctorId: int      │          │ - appointmentId: int │
   │ - appointmentDate    │          │ - amount: double     │
   │ - timeSlot: String   │          │ - paid: boolean      │
   │ - status: String     │          │ - generatedDate      │
   └──────────────────────┘          └──────────────────────┘
```

---

## ✅ Prerequisites

Make sure you have the following installed:

- **Java 17** (JDK) — [Download](https://adoptium.net/)
- **Maven 3.6+** — [Download](https://maven.apache.org/download.cgi)
- **Docker** (optional, for containerized run) — [Download](https://www.docker.com/)

Verify installations:
```bash
java -version        # Should show version 17+
mvn -version         # Should show Maven 3.6+
docker --version     # Optional
```

---

## 🚀 How to Run Locally

```bash
# 1. Clone the repository
git clone https://github.com/YOUR_USERNAME/hospital-management-system.git
cd hospital-management-system

# 2. Compile the project
mvn clean compile

# 3. Run the application
mvn exec:java
```

The application will:
1. Create a `data/` directory for the SQLite database
2. Initialize all tables automatically
3. Seed sample data (3 doctors + 2 patients) on first run
4. Display the interactive main menu

---

## 🐳 How to Run with Docker

```bash
# Build and run with Docker Compose
docker-compose up --build

# To interact with the console app
docker attach hospital-management-system

# To stop
docker-compose down
```

The SQLite database is persisted in the `./data/` directory via a Docker volume mount.

---

## 📤 How to Push to GitHub

```bash
# 1. Initialize a git repository
git init

# 2. Add all files
git add .

# 3. Create initial commit
git commit -m "Initial commit: Hospital Management System - OOP Capstone"

# 4. Create a new repository on GitHub (via browser)
#    Go to https://github.com/new and create 'hospital-management-system'

# 5. Add remote and push
git remote add origin https://github.com/YOUR_USERNAME/hospital-management-system.git
git branch -M main
git push -u origin main
```

---

## 📱 Menu Structure

```
Main Menu
├── 1. Patient Management
│   ├── 1. Register New Patient
│   ├── 2. View All Patients
│   ├── 3. Search Patient by ID
│   ├── 4. Update Patient Info
│   ├── 5. Delete Patient
│   └── 6. Back
├── 2. Doctor Management
│   ├── 1. Add New Doctor
│   ├── 2. View All Doctors
│   ├── 3. Search by Specialization
│   ├── 4. Toggle Doctor Availability
│   └── 5. Back
├── 3. Appointment Management
│   ├── 1. Schedule Appointment
│   ├── 2. View All Appointments
│   ├── 3. View Appointments by Patient
│   ├── 4. Cancel Appointment
│   ├── 5. Mark as Completed
│   └── 6. Back
├── 4. Billing Management
│   ├── 1. Generate Bill for Appointment
│   ├── 2. View All Bills
│   ├── 3. View Pending Bills
│   ├── 4. Mark Bill as Paid
│   └── 5. Back
└── 5. Exit
```

---

## 💻 Sample Output

```
═══════════════════════════════════════════════════════
   _   _  __  __  ____
  | | | ||  \/  |/ ___|
  | |_| || |\/| |\___ \
  |  _  || |  | | ___) |
  |_| |_||_|  |_||____/

  Hospital Management System v1.0
  OOP Capstone Project — Java 17 + SQLite
═══════════════════════════════════════════════════════

[DB] Connected to SQLite database successfully.
[DB] All tables initialized successfully.
[DB] Seeded 3 sample doctors.
[DB] Seeded 2 sample patients.

╔══════════════════════════════════════════════╗
║   🏥  HOSPITAL MANAGEMENT SYSTEM  🏥        ║
╠══════════════════════════════════════════════╣
║   1. 👤 Patient Management                  ║
║   2. 🩺 Doctor Management                   ║
║   3. 📅 Appointment Management              ║
║   4. 💰 Billing Management                  ║
║   5. 🚪 Exit                                ║
╚══════════════════════════════════════════════╝
Enter your choice:
```

---

## 🗄 Database Schema

The system uses SQLite with the following tables:

| Table | Description |
|-------|-------------|
| `patients` | Stores patient records (name, age, blood group, medical history) |
| `doctors` | Stores doctor records (name, specialization, availability) |
| `appointments` | Links patients and doctors with date, time, and status |
| `bills` | Tracks billing for completed appointments |

All tables are auto-created on first run. Sample data is seeded automatically.

---

## 👥 Authors

- Built as an OOP Capstone Project

## 📄 License

This project is for educational purposes.
