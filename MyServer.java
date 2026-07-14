/* 
Problem Statement: To develop any distributed application through implementing client-server communication programs based on Java Sockets.
*/

import java.io.*;
import java.net.*;

public class MyServer {
    public static void main(String[] args) throws Exception {
        int port = 5555;
        if (args.length >= 1) {
            try {
                port = Integer.parseInt(args[0].trim());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid port number. Usage: java MyServer [port]");
                return;
            }
        }

        // Reading input from KeyBoard
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Creating a port for communication
        try (ServerSocket ss = new ServerSocket(port)) {
            System.out.println("Server Initiated on port " + port + ", Waiting for Client to Connect...");

            // Binding Client and Server on port 5555
            try (Socket s = ss.accept();
                    OutputStream ostream = s.getOutputStream();
                    PrintWriter pw = new PrintWriter(ostream, true);
                    InputStream istream = s.getInputStream();
                    BufferedReader recieve = new BufferedReader(new InputStreamReader(istream))) {
                System.out.println("Client Connected");

                // Client Message and Server Message objects
                String servermessage;
                String clientmessage;

                while (true) {
                    // Read the inputstream of the client from the socket
                    clientmessage = recieve.readLine();
                    if (clientmessage == null) {
                        System.out.println("Client disconnected. Terminating connection.");
                        break;
                    }

                    System.out.println("Client: " + clientmessage);

                    // if the message is bye end the communication here
                    if ("bye".equals(clientmessage)) {
                        break;
                    }

                    // Server writing its message
                    System.out.print("Server: ");
                    servermessage = br.readLine();

                    if (servermessage == null) {
                        System.out.println("Input stream closed. Terminating connection.");
                        break;
                    }

                    // print writer object sending the message to the socket through outputstream
                    pw.println(servermessage);
                    if ("bye".equals(servermessage)) {
                        break;
                    }
                }
            }
        }

        System.out.println("Connection Terminated");
    }
}
