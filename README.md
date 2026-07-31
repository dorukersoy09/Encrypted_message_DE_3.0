# Encrypted_message_DE_3.0

A secure desktop messaging application built with **JavaFX, FastAPI, and custom encryption systems**.

JavaFXEncryptor is a cross-platform desktop communication application that allows users to exchange text messages, send optimized images, and communicate through a client-server architecture.

The project combines a JavaFX desktop client with a Python FastAPI backend while integrating **DECompressor**, a custom image compression application, for optimized image sharing.

---

# Overview

JavaFXEncryptor was developed as a personal full-stack software engineering project focused on:

- Desktop application development
- Client-server architecture
- Network communication
- Secure messaging systems
- API development
- Image processing integration
- User interface engineering

The goal of this project was to create a modern messaging experience inspired by applications such as Discord and WhatsApp while building every major component independently.

---

# Features

## Messaging

- Real-time text messaging
- Automatic message synchronization
- User-to-user conversations
- Custom message bubbles
- Sender/receiver message alignment
- User search system

Messages automatically refresh without requiring users to reload the application.

---

# Image Messaging

JavaFXEncryptor supports image communication through integration with **DECompressor**.

Features:

- Image compression before sending
- Image uploading
- Image preview inside conversations
- Full-size image preview
- Image downloading
- Optimized image transfer

The sender can compress and customize images before they are uploaded to reduce file size while maintaining quality.

---

# User Interface

The application uses JavaFX to provide a modern desktop experience.

Included components:

- Dark themed interface
- User sidebar
- Search users
- Chat header
- Message display area
- Text input system
- Image sharing button
- Custom message bubbles

Custom JavaFX components:

```
MessageBubble
ImageMessageBubble
UserCard
```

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
        --------------------------------
        |                              |
 Message Storage                 Image Storage
        |
        |
              JavaFX Desktop Client
                      |
                      |
                    User 2
```

---

# Technologies Used

## JavaFX Client

| Technology | Purpose |
|-|-|
| Java | Main programming language |
| JavaFX | Desktop UI framework |
| Gson | JSON parsing |
| Java HTTP Client | API communication |

---

## Backend

| Technology | Purpose |
|-|-|
| Python | Backend language |
| FastAPI | REST API framework |
| Uvicorn | Server hosting |

---

## Image Processing

| Technology | Purpose |
|-|-|
| DECompressor | Image optimization |
| Pillow | Image processing |
| PyQt5 | Compression application UI |

---

# Project Structure

```
JavaFXEncryptor/

│
├── src/
│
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

# Installation

## Requirements

Before installing JavaFXEncryptor, install:

- Java JDK 17+
- JavaFX SDK
- Python 3.10+
- Git

---

# 1. Clone JavaFXEncryptor

```bash
git clone https://github.com/yourusername/JavaFXEncryptor.git

cd JavaFXEncryptor
```

---

# 2. Backend Setup

Navigate to the backend:

```bash
cd backend
```

Install Python dependencies:

```bash
pip install -r requirements.txt
```

Start the FastAPI server:

```bash
uvicorn main:app --host 0.0.0.0 --port 8000
```

The server will now run at:

```
http://localhost:8000
```

---

# 3. JavaFX Client Setup

Make sure JavaFX SDK is installed.

Example:

```
javafx-sdk-26.0.1
```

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

# DECompressor Installation

JavaFXEncryptor uses DECompressor for image optimization.

DECompressor is a separate Python desktop application.

Repository:

```
https://github.com/yourusername/DECompressor
```

---

# Installing DECompressor

Clone the repository:

```bash
git clone https://github.com/yourusername/DECompressor.git
```

Enter the directory:

```bash
cd DECompressor
```

Create a virtual environment:

```bash
python -m venv venv
```

Activate it.

## macOS/Linux

```bash
source venv/bin/activate
```

## Windows

```bash
venv\Scripts\activate
```

Install dependencies:

```bash
pip install -r requirements.txt
```

Run:

```bash
python UI.py
```

---

# Using Image Sharing

To send an image:

1. Open JavaFXEncryptor
2. Select a user
3. Press the image button
4. DECompressor opens
5. Select an image
6. Configure:

- Compression quality
- Image size
- Output format
- Metadata options

7. Export the compressed image
8. The image is uploaded automatically
9. The receiver sees the image in the chat

---

# Network Configuration

JavaFXEncryptor supports communication between devices connected to the same network.

By default:

```
localhost:8000
```

only works on the same computer.

---

## Enable Local Network Communication

Find the computer's local IP address.

### macOS

```bash
ipconfig getifaddr en0
```

Example:

```
192.168.84.171
```

---

Start FastAPI:

```bash
uvicorn main:app --host 0.0.0.0 --port 8000
```

---

Update the Java client:

```java
private static final String SERVER =
"http://192.168.84.171:8000";
```

Now devices connected to the same Wi-Fi network can communicate.

---

# Encryption System

JavaFXEncryptor includes a dedicated encryption module:

```
crypto/

CryptoUtils.java
```

The encryption system is separated from the messaging system, allowing future improvements.

Planned improvements:

- AES encryption
- Public/private key exchange
- End-to-end encryption
- Secure key management

---

# API Endpoints

## Send Message

```
POST /send-message
```

---

## Send Image

```
POST /send-image
```

---

## Retrieve Messages

```
GET /messages/{username}
```

---

## Image Retrieval

```
GET /image/{filename}
```

---

# Troubleshooting

## Application does not start

Check:

- Java version
- JavaFX installation
- Correct module path
- Gson library location

---

## Cannot connect to server

Check:

- FastAPI is running
- Devices are on the same Wi-Fi
- Firewall allows port 8000
- Correct IP address is configured

---

## Images do not appear

Check:

- DECompressor exported the image successfully
- Backend upload folder exists
- Image endpoint is reachable

---

# Future Improvements

Planned features:

- Real database system
- User authentication
- Account creation
- Password hashing
- End-to-end encryption
- Message timestamps
- Read receipts
- Typing indicators
- Online status
- Cloud deployment
- Mobile version
- Professional installers

---

# Screenshots

(Add application screenshots here)

Recommended screenshots:

- Main chat interface
- User list
- Image preview
- DECompressor integration
- Multiple device communication

---

# Author

## Doruk Ersoy

Developed as a personal software engineering project focused on:

- Java desktop development
- Backend engineering
- Network programming
- Secure communication
- Image processing systems

---

# License

Copyright © 2026 Doruk Ersoy

All rights reserved.

This project is provided for educational and portfolio purposes only.

No part of this software may be copied, modified, distributed, or used commercially without explicit written permission from the author.
