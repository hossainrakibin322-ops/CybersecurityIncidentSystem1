# 🛡️ Cybersecurity Incident Management System

A Java-based **Cybersecurity Incident Management System** built using Object-Oriented Programming (OOP) principles, featuring both a **Java Swing Graphical User Interface (GUI)** and a **Console (CLI)** version.

---

## ✨ Features

- **Role-Based Access Control (RBAC):**
  - **Admin (`Rakib`):** Can create incidents, assign incidents to analysts, update statuses, generate reports, and delete incidents.
  - **Analyst (`Rafi`):** Can view incidents, investigate assigned tasks, and update incident statuses (`Open`, `Investigating`, `Closed`).
- **Incident Categorization & Dynamic Severity Scoring:**
  - Supports **Malware**, **Phishing**, and **Data Breach** incident types.
  - Automatically calculates a severity score (`1–10`) based on the incident category and number of affected systems.
- **Automated Recommended Actions & Audit History:**
  - Provides tailored security response recommendations for each incident type.
  - Maintains a timestamped audit log (`yyyy-MM-dd HH:mm`) tracking creation, assignment, and status updates.
- **Dual Interface:**
  - **GUI Version (`IncidentGUI.java`):** Interactive Java Swing dashboard with a live incident table, creation form, action buttons, and report viewer.
  - **Console Version (`Main.java`):** Menu-driven command-line interface with input validation and exception handling.

---

## 🏗️ Project Structure

```text
CybersecurityIncidentSystem/
└── src/
    ├── User.java               # Abstract User class & Admin, Analyst subclasses
    ├── Incident.java           # Abstract Incident base class with severity & history logic
    ├── SecurityIncident.java   # Concrete subclass for Malware, Phishing, Data Breach
    ├── IncidentManager.java    # Core business logic & role-based permission checks
    ├── IncidentGUI.java        # Java Swing GUI application entry point
    └── Main.java               # Console (CLI) application entry point
