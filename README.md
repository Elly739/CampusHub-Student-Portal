# CampusHub — Modern Student Portal 🎓

CampusHub is a professional-grade Android application designed for university students. Built with **Kotlin** and **Material Design 3**, it provides a seamless experience for managing academic activities, exploring courses, and maintaining a digital student identity.

![Zetech Branding](app/src/main/res/drawable/zetech_logo.png)

## 🚀 Key Features

### 🔐 Secure Authentication
- **Firebase Auth Integration**: Real user accounts with secure email/password login.
- **Persistent Sessions**: Smart Splash screen that automatically logs in returning students.
- **Personalized Identity**: Student names and profiles are managed directly through Firebase.

### 🏠 Interactive Dashboard (v2)
- **Academic Overview**: Quick-access cards for Courses, Registrations, Notices, and Events.
- **Material 3 UI**: Modern card-based design with professional Zetech University branding.
- **Dynamic Content**: Personalized "Welcome back" greeting and live system date.

### 📚 Course Management
- **Professional Lists**: High-performance `RecyclerView` architecture for smooth scrolling.
- **Master-Detail Flow**: Tap any course card to see full programme details, including duration and career opportunities.
- **Hero Details**: Beautifully designed course pages with accent branding and "Favourite" capabilities.

### 👤 Student Profile
- **Digital ID**: Secure profile area displaying student information and academic status.
- **Session Control**: Professional logout flow with confirmation dialogs.

## 🛠️ Tech Stack & Architecture

- **Language**: Kotlin 1.9+
- **UI Framework**: XML with **Material Design 3**
- **Navigation**: Jetpack Navigation Component (Single Activity Architecture)
- **Data Binding**: View Binding for type-safe view interaction
- **Backend**: Firebase Authentication
- **Architecture Patterns**: 
    - Master-Detail Pattern
    - Fragment Communication (Bundles/Navigation Args)
    - Model-View Separation

## 📸 Project Evolution
This project evolved from a functional academic assignment into a production-ready portfolio piece.
- **v1**: Core functional requirements (Login, Home, Register).
- **v2**: UI/UX overhaul, Custom Adapters, and Branded Visual Identity.
- **v3**: Firebase Integration and Real Authentication.

## 🏛️ Branding
Aligned with **Zetech University's** official identity:
- **Primary Color**: Zetech Blue (#0057B8)
- **Secondary Color**: Zetech Dark Blue (#003B73)
- **Motto**: *"Inventing the future"*

---
*Developed by Elly Okello*
