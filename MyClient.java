/* 
Problem Statement: To develop any distributed application through implementing client-server communication programs based on Java Sockets.
*/

import java.io.*;
import java.net.*;

public class MyClient {
    public static void main(String[] args) throws Exception {
        String host = "127.0.0.1";
        int port = 5555;

        if (args.length >= 1 && args[0] != null && !args[0].trim().isEmpty()) {
            host = args[0].trim();
        }

        if (args.length >= 2) {
            try {
                port = Integer.parseInt(args[1].trim());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid port number. Usage: java MyClient [host] [port]");
                return;
            }
        }

        // Reading input from KeyBoard
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // The socket object takes ip and port number of the server which client wants
        // to connect
        try (Socket s = new Socket(host, port);
                OutputStream ostream = s.getOutputStream();
                PrintWriter pw = new PrintWriter(ostream, true);
                InputStream istream = s.getInputStream();
                BufferedReader recieve = new BufferedReader(new InputStreamReader(istream))) {
            System.out.println("Connected to Server, Please type your message and hit Enter to send");

            // Client Message and Server Message objects
            String clientmessage;
            String servermessage;

            while (true) {
                // Input Message to be sent to Server
                System.out.print("Client: ");
                clientmessage = br.readLine();

                if (clientmessage == null) {
                    System.out.println("Input stream closed. Terminating connection.");
                    break;
                }

                // print writer object sending the message to the socket through outputstream
                pw.println(clientmessage);

                // if the message is bye end the communication here
                if ("bye".equals(clientmessage)) {
                    break;
                }

                // Read the inputstream of the server from the socket
                servermessage = recieve.readLine();
                if (servermessage == null) {
                    System.out.println("Server disconnected. Terminating connection.");
                    break;
                }

                System.out.println("Server: " + servermessage);

                // if the message is bye end the communication here
                if ("bye".equals(servermessage)) {
                    break;
                }
            }
        }

        System.out.println("Connection Terminated");
    }
}
