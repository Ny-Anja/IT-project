# myFTP – Java FTP Server

A simple client-server File Transfer Protocol (FTP) application built in Java. The server authenticates users and allows them to browse their assigned directories and download files over a TCP socket connection.

## How It Works

The system uses two ports and a two-handler architecture:

- **Port 6777** handles the initial connection and user authentication
- **Port 6778** handles file browsing and transfer after successful login

On connection, the client enters a username and password, which the server validates against a user credentials file. Once authenticated, the client can browse their assigned directories and request files to download.

## Project Structure

```
myFTP/
├── Server.java          # Entry point — listens on port 6777, spawns ClientHandler1 threads
├── ClientHandler1.java  # Handles authentication, validates credentials, opens port 6778
├── ClientHandler2.java  # Handles directory browsing and file transfer
└── Client.java          # Client — connects, authenticates, browses, and receives files
```

## Setup

### Server-side files required

| File | Description |
|---|---|
| `User.txt` | Stores usernames and passwords (space-separated, one per line) |
| `directories.txt` | Maps each username to their assigned directory path |

Update the file paths in the source before running:

- `ClientHandler1.java` → `DirectoryToUserInfo` (path to `User.txt`)
- `ClientHandler2.java` → `UserContentDirectories` (path to `directories.txt`)
- `Client.java` → `ReceivedFilesDirectory` (path where downloaded files are saved)

### Running the application

**Start the server:**
```bash
javac myFTP/*.java
java myFTP.Server
```

**Start the client** (in a separate terminal):
```bash
java myFTP.Client
```

Then follow the prompts — enter the server IP, username, and password to connect.

## Requirements

- Java JDK 8 or higher
- Both client and server on the same network (or use `localhost` for local testing)
