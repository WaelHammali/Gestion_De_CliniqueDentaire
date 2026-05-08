# 🦷 RendezvousJEE — Dental Appointment Management Backoffice

A **Jakarta EE** backoffice application for managing dental clinic appointments, patients, dentists, and medical acts. Built with Java 17, JPA/Hibernate, and stateless EJBs.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Domain Model](#domain-model)
- [Features](#features)
- [Getting Started](#getting-started)
- [Configuration](#configuration)
- [Known Issues](#known-issues)

---

## Overview

RendezvousJEE is a server-side Java EE application that provides the backend logic for a dental clinic management system. It handles:

- Patient and dentist registration
- Appointment (Rendezvous) scheduling
- Medical acts (ActeMedical) tracking per appointment
- Medical service catalog (ServiceMedical)

---

## Tech Stack

| Technology | Version |
|---|---|
| Java | 17 |
| Jakarta EE | 10.0.0 |
| Hibernate ORM | 6.2.0.Final |
| Maven | 3.x |
| Packaging | WAR |
| Application Server | WildFly / JBoss (JTA datasource) |

---

## Project Structure

```
RendezvousJEE/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   ├── com/enit/backoffice/project/entities/
        │   │   ├── Patient.java
        │   │   ├── Dentiste.java
        │   │   ├── Rendezvous.java
        │   │   ├── ActeMedical.java
        │   │   └── ServiceMedical.java
        │   ├── com/enit/backoffice/projet/services/
        │   │   ├── PatientService.java
        │   │   ├── DoctorService.java
        │   │   ├── AppointmentService.java
        │   │   └── UserService.java
        │   └── com/example/demo/dto/
        │       ├── PatientDTO.java
        │       ├── DoctorDTO.java
        │       ├── AppointmentDTO.java
        │       └── UserDTO.java
        ├── resources/
        │   └── META-INF/
        │       └── persistence.xml
        └── webapp/
            └── WEB-INF/
                └── web.xml
```

---

## Domain Model

```
Patient ──────────┐
                  ▼
              Rendezvous ──────► ActeMedical ◄──── ServiceMedical
                  ▲
Dentiste ─────────┘
```

### Entities

| Entity | Table | Description |
|---|---|---|
| `Patient` | `Patient` | Clinic patient with personal and medical info |
| `Dentiste` | `Dentiste` | Dentist with speciality and contact details |
| `Rendezvous` | `Rendezvous` | Appointment linking a patient and a dentist |
| `ActeMedical` | `ActeMedical` | Medical act performed during an appointment |
| `ServiceMedical` | `ServiceMedical` | Catalog of available medical services and pricing |

### Key Relationships

- A **Patient** can have many **Rendezvous** (OneToMany)
- A **Dentiste** can have many **Rendezvous** (OneToMany)
- A **Rendezvous** can have many **ActeMedical** (OneToMany)
- A **ServiceMedical** can be linked to many **ActeMedical** (OneToMany)

---

## Features

### Patient Management (`PatientService`)
- Add, update, delete patients
- Find patient by ID
- List all patients

### Doctor Management (`DoctorService`)
- Add, update, delete dentists
- Find dentist by ID or specialization
- List all dentists

### Appointment Management (`AppointmentService`)
- Create, update, cancel appointments
- Search appointments by patient, doctor, date, or status
- List all appointments

### User Management (`UserService`)
- Look up patients acting as users
- Search by email, username, or role

---

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.x
- WildFly or JBoss application server

### Build

```bash
git clone https://github.com/dhieeddine/RendezvousJEE.git
cd RendezvousJEE
mvn clean package
```

This produces `target/rendezvous-backoffice.war`.

### Deploy

Copy the WAR to your WildFly deployments folder:

```bash
cp target/rendezvous-backoffice.war $WILDFLY_HOME/standalone/deployments/
```

---

## Configuration

### Persistence Unit

The app uses a JTA datasource configured in `src/main/resources/META-INF/persistence.xml`:

```xml
<persistence-unit name="RendezVousPU" transaction-type="JTA">
    <jta-data-source>java:jboss/datasources/ExampleDS</jta-data-source>
</persistence-unit>
```

Update the `jta-data-source` JNDI name to match your server's datasource configuration. The schema is auto-updated on each deployment (`schema-generation.database.action = update`).

---

## Known Issues

> These are existing bugs and design notes worth addressing before production use.

- **JPQL field mismatches** in `AppointmentService`: queries reference field names (`a.doctor.id`, `a.appointmentDate`, `a.status`) that don't match the actual entity fields (`dentiste`, `dateRv`/`heureRv`, `statutRv`).
- **ID type mismatch**: service methods accept `Long` IDs while entity primary keys are declared as `Integer`.
- **Package typo**: entities live in `project`, services in `projet`.
- **DTOs are disconnected**: `com.example.demo.dto` classes are not mapped to or from the entities.
- **No REST layer**: no JAX-RS resources or Servlets are implemented yet.

---

## License

This project is for educational purposes (ENIT backoffice project).
