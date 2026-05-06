# Encrypted Keylogger

A secure Java application for capturing and encrypting keyboard inputs with AES-256 encryption. This educational project demonstrates keystroke logging, encryption, decryption, and GUI development using Java Swing.

## Features

✅ **Real-time Keystroke Capture** - Captures keyboard input in real-time  
✅ **AES-256 Encryption** - Encrypts all keystrokes with 256-bit AES encryption  
✅ **IV Support** - Uses random Initialization Vectors for enhanced security  
✅ **Professional GUI** - User-friendly Swing interface with status indicators  
✅ **Start/Stop Controls** - Easy logging management  
✅ **Real-time Counter** - Displays total keystrokes captured  
✅ **Decryption Viewer** - Decrypt and view captured keystrokes with correct key  
✅ **Export Functionality** - Export logs to CSV or TXT format  
✅ **Auto Backup** - Automatic backup when clearing logs  
✅ **Timestamped Logs** - Each keystroke stored with timestamp  

## Project Structure

```
├── KeyloggerMain.java          # Main entry point with menu
├── EncryptedKeyLogger.java      # Main GUI and logging component
├── EncryptionUtils.java         # AES-256 encryption/decryption utilities
├── LogManager.java              # Log file management and export
├── DecryptorGUI.java            # Decryption viewer interface
├── encrypted_keystrokes.log     # Encrypted keystroke log file
└── backups/                     # Automatic backup folder
```

## How It Works

1. **Launch Application**: Run `java KeyloggerMain`
2. **Main Menu**: Choose "Start Keylogger" or "View Decrypted Logs"
3. **Encryption Key**: Enter a 16, 24, or 32 character encryption key
4. **Start Logging**: Click "Start" button to begin capturing keystrokes
5. **Type Normally**: All typed text appears in GUI and is encrypted in background
6. **View Logs**: Use "View" button to decrypt and read captured keystrokes
7. **Export Data**: Export to CSV or TXT format for analysis
8. **Clear Logs**: Clear logs with automatic backup creation

## Technical Stack

- **Language**: Java (JDK 24)
- **UI Framework**: Swing
- **Encryption**: AES/CBC/PKCS5Padding (256-bit)
- **Key Management**: User-specified keys (16, 24, or 32 bytes)

## Compilation & Execution

### Requirements
- Java Development Kit (JDK) 8 or higher
- Windows/Linux/Mac OS

### Compile
```bash
javac *.java
```

### Run
```bash
java KeyloggerMain
```

## Default Encryption Key
```
MySecureKey123456
```
(16 characters - 128-bit AES)

## Security Notes

⚠️ **Educational Purpose Only** - This project is for learning encryption and GUI development.

- Uses AES/CBC/PKCS5Padding for encryption
- Supports 128-bit (16 chars), 192-bit (24 chars), and 256-bit (32 chars) keys
- Each keystroke uses a random IV (Initialization Vector)
- Base64 encoding for safe storage
- Only user with correct key can decrypt logs

## File Descriptions

### KeyloggerMain.java
- Entry point of the application
- Displays main menu with options
- Handles key input dialog
- Shows application information

### EncryptedKeyLogger.java
- Main GUI window for keystroke capture
- Implements KeyListener for keyboard input
- Manages logging start/stop
- Displays real-time keystroke counter and status
- Handles export and clear operations

### EncryptionUtils.java
- AES-256 encryption and decryption utilities
- Generates random keys
- Handles IV management
- Provides encrypt() and decrypt() methods

### LogManager.java
- Manages keystroke log file operations
- Creates timestamped log entries
- Exports logs to CSV and TXT formats
- Creates and manages backups
- Counts total keystrokes

### DecryptorGUI.java
- Displays decrypted keystrokes in separate window
- Allows copying decrypted text to clipboard
- Provides save functionality
- Shows keystroke count

## Example Output

### Encrypted Log File
```
2026-05-07 10:30:45 | rO8N2x5K9pL+vQmJhGfE==
2026-05-07 10:30:46 | tF6P3qMk7sX8wBvCdH+N==
```

### Decrypted Output
```
2026-05-07 10:30:45 | A
2026-05-07 10:30:46 | B
```

## Usage Example

1. Start the application
2. Click "Start Keylogger"
3. Enter key: `MySecureKey123456`
4. Type: "Hello World"
5. Click "View" → All text decrypts to: "Hello World"
6. Click "Export" → Choose CSV or TXT

## Future Enhancements

- [ ] Database support (SQLite/MySQL)
- [ ] Multi-user support
- [ ] Advanced filtering and search
- [ ] Statistics dashboard
- [ ] Cloud backup integration
- [ ] Stealth mode with hidden window
- [ ] Keyboard layout support for different languages

## Educational Value

This project teaches:
- Java GUI development with Swing
- Encryption and decryption concepts
- Event handling (KeyListener)
- File I/O operations
- Multi-threading basics
- Cryptographic libraries usage
- Application architecture design

## License

Educational project - For learning purposes only

## Author

Created for Information Security project

## Disclaimer

⚠️ This software is provided for educational purposes only. Unauthorized keystroke logging or monitoring of others' devices without consent is illegal in most jurisdictions. Users are responsible for complying with all applicable laws and regulations.

---

**Repository**: https://github.com/ilovectg/EncryptedKeylogger
