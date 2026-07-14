# Java Socket Programming Lab

## Objective
Develop a simple distributed application using Java Sockets by implementing client-server communication.

## Files
- `MyServer.java` - Server program (listens for client on a TCP port)
- `MyClient.java` - Client program (connects to server and exchanges messages)

## Prerequisites
- JDK installed
- `java` and `javac` available in terminal PATH

Verify:

```powershell
java -version
javac -version
```

## Compile
From this folder:

```powershell
javac MyServer.java MyClient.java
```

## Run
Open two terminals in the same folder.

Terminal 1 (Server):

```powershell
java MyServer
```

Terminal 2 (Client):

```powershell
java MyClient
```

## Communication Flow
1. Start server first.
2. Start client second.
3. Type a message in client and press Enter.
4. Server receives it and prompts for server reply.
5. Continue exchanging messages.
6. Type `bye` on either side to terminate connection.

Both sides print:

```text
Connection Terminated
```

## Optional Arguments (Implemented)
You can override defaults if needed.

### Server
Default port: `5555`

```powershell
java MyServer 6000
```

### Client
Default host/port: `127.0.0.1 5555`

```powershell
java MyClient 127.0.0.1 6000
```

## Troubleshooting
### 1) Connection refused
Cause: Server is not running, wrong host/port, or server exited.

Fix:
- Start server first.
- Ensure client uses same host/port as server.

### 2) Address already in use: bind
Cause: Port already occupied by another process (often old Java server instance).

Find process on port 5555:

```powershell
netstat -ano | findstr :5555
```

Stop by PID:

```powershell
taskkill /PID <PID> /F
```

Or use a different port for both server and client.

## Viva/Exam Notes (Short)
- `ServerSocket` listens for incoming client connections.
- `Socket` establishes client-server communication channel.
- `BufferedReader` reads console and socket input (line-based).
- `PrintWriter` sends line-based output.
- Communication continues in a loop until `bye` is sent.
- Current implementation handles one client at a time.
