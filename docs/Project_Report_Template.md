# Project Report: Smart Campus Event Management System

## 1. Project Overview
The **Smart Campus Event Management System** is designed to streamline the organization, discovery, and registration of campus events. It provides a centralized platform for students to stay informed about upcoming workshops, seminars, and extracurricular activities, while offering administrators an efficient tool to manage these events.

### Objectives
- Simplify event discovery for students.
- Provide a seamless registration process.
- Offer administrators a dashboard to create and track events and registrations.

## 2. Architecture & Technologies Used
- **Backend Framework**: Spring Boot (Java)
- **Frontend Templates**: Thymeleaf, HTML5, CSS3, JavaScript
- **Database**: H2 Database (In-Memory for development/testing)
- **Architecture Pattern**: Model-View-Controller (MVC)

## 3. Core Modules
- **Event Management (Admin)**: CRUD operations for campus events (Create, Read, Update, Delete).
- **Student Portal**: Viewing upcoming events and managing personal registrations.
- **Registration System**: Form-based registration linked to specific events.

## 4. Innovation Module
As part of the advanced features implementation, an Innovation Module was integrated using pure frontend technologies (HTML, CSS, JavaScript) without relying on paid external APIs.

### 4.1. Campus Assistant Chatbot
A rule-based, interactive chatbot was integrated directly into the application's global layout. 
- **Features**: The chatbot provides instant answers to frequently asked questions (FAQs) such as "How do I register?", "Where is the admin portal?", and "What events are coming up?".
- **Implementation**: Built using pure JavaScript, it uses simple pattern matching to provide predefined responses, offering an immediate self-service helpdesk for students navigating the platform.
- **UI/UX**: It features a modern, floating interface with message bubbles, typing indicators, and a toggleable chat window, matching the application's glassmorphism design.

### 4.2. Interactive JavaScript Prompts
To enhance user interaction and prevent accidental form submissions, custom interactive modal prompts were implemented.
- **Features**: Instead of standard browser alerts, the system uses custom-styled, non-blocking modals to confirm critical actions like event registration.
- **Implementation**: The registration form submission is intercepted using JavaScript (`event.preventDefault()`). A custom DOM element (the modal) is displayed, requiring the user to explicitly confirm or cancel the action before the actual HTTP POST request is sent.
- **Benefits**: Improves user experience (UX) by providing a consistent, branded interface for alerts and confirmations.

## 5. Conclusion
The Smart Campus Event Management System effectively demonstrates the practical application of full-stack web development using Spring Boot. The addition of the Innovation Module showcases the ability to enhance user experience and provide advanced features (like chatbots and custom interactive UI elements) using fundamental web technologies.
