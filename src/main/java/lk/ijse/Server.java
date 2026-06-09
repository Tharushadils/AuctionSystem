package lk.ijse;

import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    private static final int PORT = 6000;
    private static final Map<String, DataOutputStream> clients = new HashMap<>();

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Auction Server Started - Port: " + PORT);
            System.out.println("Item: Vintage Watch | Starting Price: LKR 5,000");

            while (true) {
                Socket socket = serverSocket.accept();
                new ClientHandler(socket).start();
            }
        } catch (IOException e) {
            System.err.println("Server Error: " + e.getMessage());
        }
    }

    private static class ClientHandler extends Thread {
        private final Socket socket;
        private String username;
        private DataInputStream in;
        private DataOutputStream out;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                in = new DataInputStream(socket.getInputStream());
                out = new DataOutputStream(socket.getOutputStream());

                String requestedName = in.readUTF();
                synchronized (clients) {
                    username = requestedName;
                    clients.put(username, out);
                }

                out.writeUTF(username);
                out.flush();

                String message;
                while ((message = in.readUTF()) != null) {
                    broadcast(username, message);
                }
            } catch (IOException e) {
                System.out.println(username + " left the chat.");
            }
        }

        private void broadcast(String sender, String msg) {
            synchronized (clients) {
                for (DataOutputStream clientOut : clients.values()) {
                    try {
                        clientOut.writeUTF(sender + ": " + msg);
                        clientOut.flush();
                    }
                    catch (IOException e) {
                        System.out.println("Error.");

                    }
                }
            }
        }

    }
}