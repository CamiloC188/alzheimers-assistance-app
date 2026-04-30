# Alzheimer's Assistance App

Mobile application developed to support people in early stages of Alzheimer's disease and assist their caregivers in managing daily activities and improving memory retention. Helping improve the quality of life of people living with Alzheimer’s and supporting those who care for them.

---

## Overview

This project is an Android mobile application developed to help people diagnosed with early-stage Alzheimer’s. It provides tools for memory stimulation, daily activity tracking, and caregiver-patient interaction.

The application is divided into two main modules:
- Patient module
- Caregiver module

---

## Description

This application provides a dual-module system (patient and caregiver) designed to enhance communication, organization, and cognitive support for individuals with Alzheimer's.

The app focuses on improving daily life through reminders, activity tracking, memory reinforcement, and interactive exercises tailored for cognitive stimulation.

---

## Technologies

- Android Studio
- Java
- MySQL (remote database - previously hosted)
- XML (Android UI)
- REST APIs

---

## Architecture

- MVC-based Android structure
- REST API communication
- Local data handling and synchronization

---

## Features

### Patient Module
- Daily mood tracking
- Caregiver information display
- Activity management:
  - Pending
  - Completed
  - Incomplete
  - Canceled
- Notifications and reminders for scheduled activities
- Memory gallery with photos and personalized notes
- Cognitive games:
  - Number sequence memory
  - Matching pairs (numbers and images)
  - Memory recall exercises

---

### Caregiver Module
- Patient management (view and remove patients)
- Activity scheduling:
  - Title
  - Description
  - Start time and end time
- Edit and update scheduled activities
- Patient history tracking
- Profile management (caregiver and patient information)
- Application feedback survey
- Relaxation music section
- Access to cognitive games

---

## Screenshots

### App Logo
<p align="center">
  <img src="logo.png" width="250"/>
</p>

### Sign Up
<p align="center">
  <img src="signup.png" width="300"/>
</p>

### Patient - To Do List
<p align="center">
  <img src="patientstodolist.png" width="300"/>
</p>

### Memory Gallery
<p align="center">
  <img src="memoriesgallery.png" width="300"/>
</p>

### Games
<p align="center">
  <img src="gameslist.png" width="300"/>
</p>

### Caregiver - Functions
<p align="center">
  <img src="caregiverfuntions.png" width="300"/>
</p>

### Caregiver - Activity Assignment
<p align="center">
  <img src="caregiveractivitiesassignment.png" width="300"/>
</p>

### Patient Management
<p align="center">
  <img src="patientsmodule.png" width="300"/>
</p>

---

## How to Run the Project

This project was originally connected to a remote MySQL database hosted online, which is no longer available.

To run the project locally, you may need to:

1. Set up a local server using XAMPP or similar tools
2. Create a MySQL database with the required structure
3. Update the database connection settings in the project
4. Run the application using Android Studio

Note: Database scripts are not included, so manual configuration may be required.

---

## Setup

> Note: The original backend hosted online is no longer active.

To run this project locally:

1. Clone the repository  
2. Open the project in Android Studio  
3. Set up a local server using XAMPP (Apache + MySQL)  
4. Create and configure the database manually  
5. Update API endpoints and database connections  
6. Run the application on an emulator or physical device  

---

## Limitations

- The original online backend is no longer available  
- Requires manual local backend configuration to fully function  

---

## Notes

This project focuses on functionality, user experience, and application logic.  
Future versions will include a fully deployable backend and database setup.

---

## Future Improvements

- Cloud database integration
- Push notifications enhancement
- Improved UI/UX design
- Performance optimization

---

## Project Status

This project was developed as an academic thesis and is not currently deployed in production.

---

## Author

- Camilo Canasteros  
Systems Engineer | Aspiring Software Developer  
- Heidy Montero
