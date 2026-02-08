# Vehicles of Interest (VOI) Desktop Application

## Overview

The **Vehicles of Interest (VOI) Desktop Application** is a desktop system designed to manage, search, and maintain records of vehicles of interest for operational use.
The application provides intuitive navigation, powerful filtering, and full CRUD (Create, Read, Update, Delete) functionality for vehicles, reasons, makes, and models.

The graphical interface is built using **Java Swing** in **Apache NetBeans**, with data persistence powered by **Apache Derby**.

---

## Technology Stack

* **Language:** Java
* **UI Framework:** Java Swing
* **IDE:** Apache NetBeans
* **Database:** Apache Derby
* **Architecture:** Desktop CRUD application with modular management screens

---

## Application Layout

The application consists of:

* A **main window** with persistent sidebar navigation
* Dynamic content panels that change based on selected modules
* Default home screen: **Search Vehicles**

---

## Features

### Vehicle Search and Filtering

* Load all vehicles by default
* Multi-criteria filtering:

  * Owner name (fuzzy search)
  * License plate number
  * Phone number
  * Reason
  * Make
  * Model (filtered by selected make)
  * Color (dynamic values)
  * Year (dynamic values)
* Multiple filters can be applied simultaneously
* Edit/Delete enabled only when a row is selected

---

### Vehicle Management

* Add Vehicle
* Edit Vehicle
* Delete Vehicle
* Required field validation
* Input length validation matching database schema
* Quick-add dialogs for:

  * Reason
  * Make
  * Model

---

### Reasons Management

* Search reasons (fuzzy search across reason and description)
* Add / Edit / Delete reasons
* Prevent deletion when referenced by vehicles

---

### Make Management

* Search makes
* Add / Edit / Delete makes
* Prevent deletion when referenced by vehicles or models

---

### Model Management

* Search models
* Add / Edit / Delete models
* Prevent deletion when referenced by vehicles

---

## Example Screens

### Main Search Screen

<img width="975" height="515" alt="image" src="https://github.com/user-attachments/assets/268b7b91-f086-40bf-8388-5e442fe6e040" />

### Add / Edit Vehicle

<img width="977" height="725" alt="image" src="https://github.com/user-attachments/assets/22ccf4c0-03b3-4f1e-a333-f4f73713b64d" />

### Reasons Management

<img width="975" height="558" alt="image" src="https://github.com/user-attachments/assets/729301f2-986a-4d09-a07a-26f6b1d3c53a" />

### Makes Management

<img width="971" height="559" alt="image" src="https://github.com/user-attachments/assets/8b053f6f-44ee-44b2-8661-c2a944a2bcaf" />

### Models Management

<img width="971" height="623" alt="image" src="https://github.com/user-attachments/assets/5974d890-5da5-4145-901d-3105f93198a3" />

---

## Running the Application

1. Open the project in **Apache NetBeans** with compatible JDK (8+).
2. Ensure **Apache Derby** is running.
3. Configure database connection settings if necessary.
4. Build and run the project from the IDE.

---

## Version

**Version:** 1.0
**Date:** August 29, 2025

---
## Author

Matthew Pingel
