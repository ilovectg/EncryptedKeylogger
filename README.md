# 🔐 EncryptedKeylogger

### Secure Keystroke Logging & Encryption — Built with Java

<p align="center">
  <img src="https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java"/>
  <img src="https://img.shields.io/badge/Java%20Swing-GUI-5382A1?style=for-the-badge" alt="Swing"/>
  <img src="https://img.shields.io/badge/AES-128%2F192%2F256-2E8B57?style=for-the-badge" alt="AES"/>
  <img src="https://img.shields.io/badge/Status-Completed-2E8B57?style=for-the-badge" alt="Status"/>
</p>

<p align="center">
  <b>A desktop cybersecurity project exploring keyboard event handling, AES encryption, secure log storage, and GUI-based decryption.</b>
</p>

<p align="center">
  <a href="https://github.com/ilovectg/EncryptedKeylogger">
    <img src="https://img.shields.io/badge/View%20Repository-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/>
  </a>
</p>

---

## 🧠 What is this?

**EncryptedKeylogger** is an educational Java application designed to demonstrate how keyboard events can be captured, encrypted, stored, and later decrypted through a desktop interface.

Instead of storing captured information as plain text, the application encrypts the data using **AES** before writing it to the log.

The project combines:

```text
Java Event Handling
        +
Java Swing
        +
AES Cryptography
        +
File I/O
        +
Log Management
        =
EncryptedKeylogger
```

> 🎓 Built as a cybersecurity and Java programming learning project.

---

## ✨ Highlights

| 🔹 Feature               | 🔹 Description                                      |
| ------------------------ | --------------------------------------------------- |
| ⌨️ **Keystroke Capture** | Captures keyboard input through Java event handling |
| 🔐 **AES Encryption**    | Protects captured data before storage               |
| 🎲 **Random IV**         | Uses a unique initialization vector for encryption  |
| 🖥️ **Desktop GUI**      | Java Swing-based graphical interface                |
| ▶️ **Start / Stop**      | Control logging directly from the interface         |
| 🔢 **Live Counter**      | Tracks captured keystrokes in real time             |
| 🔓 **Decryption**        | View encrypted logs using the correct key           |
| 📤 **Export**            | Export decrypted records when required              |
| 🕒 **Timestamping**      | Associates records with capture time                |

---

# ⚙️ Tech Stack

<p align="center">

<img src="https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white"/>
<img src="https://img.shields.io/badge/Swing-5382A1?style=flat-square&logo=java&logoColor=white"/>
<img src="https://img.shields.io/badge/AES-2E8B57?style=flat-square"/>
<img src="https://img.shields.io/badge/File%20I%2FO-444444?style=flat-square"/>
<img src="https://img.shields.io/badge/Cryptography-6A5ACD?style=flat-square"/>

</p>

### Core Technologies

* **Java**
* **Java Swing**
* **KeyListener**
* **Java Cryptography Architecture**
* **AES**
* **File I/O**
* **Base64 Encoding**

---

# 🔐 Encryption Design

The application uses **AES symmetric encryption** to protect captured data.

### Supported Key Sizes

```text
128-bit  → 16 bytes
192-bit  → 24 bytes
256-bit  → 32 bytes
```

### Encryption Flow

```text
┌───────────────────┐
│  Keyboard Event   │
└─────────┬─────────┘
          │
          ▼
┌───────────────────┐
│   Capture Input   │
└─────────┬─────────┘
          │
          ▼
┌───────────────────┐
│ Generate Random IV│
└─────────┬─────────┘
          │
          ▼
┌───────────────────┐
│   AES Encryption  │
│    CBC + Padding  │
└─────────┬─────────┘
          │
          ▼
┌───────────────────┐
│ Base64 Encoding   │
└─────────┬─────────┘
          │
          ▼
┌───────────────────┐
│ Encrypted Storage │
└───────────────────┘
```

---

# 🏗️ Application Architecture

```text
                     ┌─────────────────┐
                     │  KeyloggerMain  │
                     └────────┬────────┘
                              │
                              ▼
                  ┌──────────────────────┐
                  │ EncryptedKeyLogger   │
                  │      Swing GUI       │
                  └──────────┬───────────┘
                             │
                     Keyboard Events
                             │
                             ▼
                  ┌──────────────────────┐
                  │   EncryptionUtils    │
                  │      AES Engine      │
                  └──────────┬───────────┘
                             │
                       Encrypted Data
                             │
                             ▼
                  ┌──────────────────────┐
                  │     LogManager       │
                  │ Storage & Export     │
                  └──────────┬───────────┘
                             │
                             ▼
                     Encrypted Logs
                             │
                             │ Correct Key
                             ▼
                  ┌──────────────────────┐
                  │    DecryptorGUI      │
                  │  Decryption Viewer   │
                  └──────────────────────┘
```

---

# 📂 Project Structure

```text
EncryptedKeylogger/
│
├── 🔹 KeyloggerMain.java
│      └── Application entry point
│
├── 🔹 EncryptedKeyLogger.java
│      └── Main GUI & keyboard event handling
│
├── 🔹 EncryptionUtils.java
│      └── AES encryption & decryption
│
├── 🔹 LogManager.java
│      └── Log storage, timestamps & export
│
├── 🔹 DecryptorGUI.java
│      └── Encrypted log viewer & decryption
│
├── 📄 .gitignore
└── 📘 README.md
```

---

# 🚀 Getting Started

## 1️⃣ Clone

```bash
git clone https://github.com/ilovectg/EncryptedKeylogger.git
```

```bash
cd EncryptedKeylogger
```

## 2️⃣ Compile

```bash
javac *.java
```

## 3️⃣ Run

```bash
java KeyloggerMain
```

> Requires **JDK 8+**. JDK 17+ is recommended for development.

---

# 🔑 Key Management

The project supports AES keys of different sizes:

```text
AES-128
AES-192
AES-256
```

The encryption key is required to decrypt the stored information.

### Important

Never commit:

```text
❌ Passwords
❌ Private keys
❌ Encryption secrets
❌ Real captured data
❌ Generated log files
```

Use a dedicated test key when experimenting with the project.

---

# 🧩 Core Components

### `KeyloggerMain`

The application entry point responsible for launching the application and connecting the main components.

### `EncryptedKeyLogger`

The primary GUI component.

Responsible for:

* Keyboard event handling
* Start / Stop controls
* Status display
* Keystroke counter
* Log operations

### `EncryptionUtils`

The cryptographic layer.

Responsible for:

* AES encryption
* AES decryption
* Key handling
* IV generation
* Encoded ciphertext

### `LogManager`

Handles:

* Encrypted log storage
* Timestamp management
* Log operations
* Export functionality
* Record management

### `DecryptorGUI`

Provides a graphical interface for:

* Loading encrypted logs
* Entering the correct key
* Decrypting records
* Viewing recovered data

---

# 🧪 Example

### Input

```text
Hello
```

### Encryption

```text
AES + Random IV
        ↓
Encrypted Ciphertext
```

### Storage

```text
Timestamp | Encoded Ciphertext
```

### Decryption

```text
Encrypted Ciphertext
        ↓
   Correct Key
        ↓
      AES
        ↓
     Hello
```

---

# 🎯 What I Learned

Building this project helped explore several concepts beyond basic Java programming:

```text
                    Java
                      │
       ┌──────────────┼──────────────┐
       ▼              ▼              ▼
    Swing        Event Handling   File I/O
       │              │              │
       └──────────────┼──────────────┘
                      ▼
                Cryptography
                      │
              ┌───────┴───────┐
              ▼               ▼
             AES             IV
              │               │
              └───────┬───────┘
                      ▼
               Secure Storage
```

### Key Learning Areas

* Object-Oriented Programming
* Java Swing
* Event-driven programming
* Keyboard event handling
* File management
* Symmetric cryptography
* AES encryption/decryption
* Initialization vectors
* Data encoding
* GUI application architecture

---

# 🔮 Future Improvements

* [ ] Replace CBC with authenticated encryption such as **AES-GCM**
* [ ] Add secure password-based key derivation
* [ ] Implement secure key storage
* [ ] Add key rotation
* [ ] Add encrypted database storage
* [ ] Add log search and filtering
* [ ] Add automated unit tests
* [ ] Improve error handling
* [ ] Add accessibility improvements to the GUI

---

# ⚠️ Ethical & Legal Disclaimer

This project is created **strictly for educational purposes**.

Keystroke logging can expose extremely sensitive information. Unauthorized monitoring of another person's device may violate privacy laws and applicable regulations.

### Use this project only:

✅ On your own device
✅ In a controlled laboratory environment
✅ For authorized security research
✅ With explicit informed consent

### Never use it for:

❌ Credential theft
❌ Unauthorized surveillance
❌ Privacy invasion
❌ Monitoring someone without consent

**Responsible use of cybersecurity knowledge is essential.**

---

# 📌 Project Status

```text
🟢 Development: Completed
🟢 Core Features: Implemented
🟢 Encryption: Implemented
🟢 GUI: Implemented
🟢 Decryption: Implemented
```

---

# 👨‍💻 Author

### **Sadia Nur Safa**

Java • Cybersecurity • Software Development

<p align="left">
  <a href="https://github.com/ilovectg">
    <img src="https://img.shields.io/badge/GitHub-ilovectg-181717?style=for-the-badge&logo=github" alt="GitHub"/>
  </a>
</p>

---

<p align="center">
  <b>🔐 Learn. Build. Secure.</b>
</p>

<p align="center">
  ⭐ If you found this project interesting, consider giving it a star!
</p>
