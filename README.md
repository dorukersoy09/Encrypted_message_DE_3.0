# Encrypted_message_DE_3.0

A secure desktop messaging application built with **JavaFX, FastAPI, and custom encryption systems**.

JavaFXEncryptor is a cross-platform chat application that allows users to communicate through a modern desktop interface with real-time messaging, image sharing, automatic message synchronization, and network-based communication.

The project combines Java desktop development with a Python backend to create a complete client-server messaging architecture.

---

# Overview

JavaFXEncryptor was developed as a personal software engineering project to explore:

- Desktop application development
- Client-server architecture
- Network communication
- Secure message transmission
- JavaFX user interface design
- API integration
- Image processing workflows

The application provides a Discord/WhatsApp-inspired messaging experience while implementing custom systems for communication, encryption, and media handling.

---

# Features

## Messaging

- Real-time text messaging
- Automatic message synchronization
- User-to-user conversations
- Message bubbles with sender alignment
- Chat interface inspired by modern messaging applications

Messages automatically update using a background refresh system without requiring users to manually reload conversations.

---

## Image Messaging

JavaFXEncryptor supports image communication between users.

Features:

- Image uploading
- Image preview inside chat
- Image bubble interface
- Full-size image preview
- Image downloading
- Integration with DECompressor for image optimization

Images are transferred through the backend API and displayed directly inside conversations.

---

## Desktop User Interface

Built completely with JavaFX.

Includes:

- Dark-themed interface
- User sidebar
- Search users
- Chat header
- Message area
- Input controls
- Image sharing button
- Conversation management

The UI uses custom JavaFX components including:

- MessageBubble
- ImageMessageBubble
- UserCard

---

# System Architecture

JavaFXEncryptor follows a client-server architecture.

```
                    User 1
                      |
                      |
              JavaFX Desktop Client
                      |
                      |
              FastAPI Backend Server
                      |
        -------------------------------
        |                             |
   Message Storage              Image Storage
        |
        |
              JavaFX Desktop Client
                      |
                      |
                    User 2
```

---

# Technologies Used

## Frontend

| Technology | Purpose |
|-|-|
| Java | Core application language |
| JavaFX | Desktop user interface |
| Gson | JSON communication |
| Java HTTP Client | API communication |

---

## Backend

| Technology | Purpose |
|-|-|
| Python | Backend language |
| FastAPI | REST API server |
| Uvicorn | Server deployment |

---

## Additional Technologies

- Custom encryption utilities
- REST API communication
- Image processing integration
- Local network communication

---

# Backend API

The FastAPI server provides multiple endpoints:

## Send Message

```
POST /send-message
```

Sends text messages between users.

---

## Send Image

```
POST /send-image
```

Uploads image messages.

---

## Retrieve Messages

```
GET /messages/{username}
```

Returns messages associated with a user.

---

## Image Access

```
GET /uploads/{filename}
```

Provides access to uploaded images.

---

# Project Structure

```
JavaFXEncryptor/

│
├── src/
│   │
│   ├── api/
│   │   └── ApiClient.java
│   │
│   ├── crypto/
│   │   └── CryptoUtils.java
│   │
│   ├── models/
│   │
│   ├── network/
│   │   └── Client.java
│   │
│   ├── storage/
│   │   └── HistoryManager.java
│   │
│   └── ui/
│       │
│       ├── Main.java
│       ├── ChatWindow.java
│       │
│       └── components/
│           ├── MessageBubble.java
│           ├── ImageMessageBubble.java
│           └── UserCard.java
│
├── backend/
│
├── lib/
│
└── README.md
```

---

# Encryption System

JavaFXEncryptor includes a custom encryption utility designed for protecting message content during communication.

The encryption layer is separated into its own module:

```
crypto/
└── CryptoUtils.java
```

This modular design allows encryption methods to be improved independently from the messaging system.

Future improvements include:

- AES encryption
- Public/private key exchange
- End-to-end encryption
- Secure key management

---

# Local Network Support

The application supports communication between devices connected to the same network.

Instead of using:

```
localhost
```

the client can connect through a local IP address:

```
192.168.x.x:8000
```

allowing multiple devices on the same Wi-Fi network to communicate.

---

# Installation

## Requirements

Install:

- Java JDK 17+
- JavaFX SDK
- Python 3.10+

---

# Running the Backend

Navigate to backend:

```bash
cd backend
```

Install dependencies:

```bash
pip install -r requirements.txt
```

Start server:

```bash
uvicorn main:app --host 0.0.0.0 --port 8000
```

---

# Running the JavaFX Client

Compile:

```bash
javac \
--module-path javafx-sdk/lib \
--add-modules javafx.controls,javafx.fxml \
-cp lib/gson-2.10.1.jar \
-d out \
$(find src -name "*.java")
```

Run:

```bash
java \
--module-path javafx-sdk/lib \
--add-modules javafx.controls,javafx.fxml \
-cp "out:lib/gson-2.10.1.jar" \
ui.Main
```

---

# Development Goals

This project was created to gain experience with:

- Java desktop development
- JavaFX UI engineering
- REST APIs
- Backend integration
- Network programming
- Encryption systems
- Software architecture

---

# Future Improvements

Planned features:

- Real database system
- User authentication
- Account creation
- Password hashing
- True end-to-end encryption
- Message timestamps
- Message status indicators
- Online/offline status
- Typing indicators
- Push notifications
- Cloud deployment
- Multi-platform installers

---

# Screenshots

(Add screenshots here)

Examples:

- Login/User selection screen
- Chat interface
- Image preview
- Messaging demonstration

---

# Author

## Doruk Ersoy

Developed as a personal software engineering project focused on:

- Secure communication systems
- Desktop applications
- Network programming
- Full-stack development

---

# License

Copyright © 2026 Doruk Ersoy

All rights reserved.

This project is provided for educational and portfolio purposes only. No part of this software may be copied, modified, distributed, or used commercially without explicit written permission from the author.
