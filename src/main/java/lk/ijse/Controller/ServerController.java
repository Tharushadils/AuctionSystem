//package lk.ijse.Controller;
//
//import javafx.application.Platform;
//import javafx.fxml.FXML;
//import javafx.scene.control.TextField;
//
//import java.awt.*;
//import java.io.DataInputStream;
//import java.io.DataOutputStream;
//import java.io.IOException;
//import java.net.ServerSocket;
//import java.net.Socket;
//import java.util.ArrayList;
//
//public class ServerController {
//
//    @FXML private javafx.scene.control.TextArea chatArea;
//    @FXML private TextField inputField;
//
//    private DataOutputStream out;
//
//    public void initialize() {
//        new Thread(() -> {
//            try (ServerSocket serverSocket = new ServerSocket(3000)) {
//                Platform.runLater(() -> chatArea.appendText("Auction Server started.\nItem: Vintage Watch | Price 5,000"));
//
//                Socket socket = serverSocket.accept();
//                Platform.runLater(() -> chatArea.appendText("Client connected!\n"));
//
//                out = new DataOutputStream(socket.getOutputStream());
//                DataInputStream in = new DataInputStream(socket.getInputStream());
//
//                while (true) {
//                    String message = in.readUTF();
//                    Platform.runLater(() -> chatArea.appendText("Client: " + message + "\n"));
//                }
//            } catch (IOException e) {
//                Platform.runLater(() -> chatArea.appendText("Server Error: " + e.getMessage() + "\n"));
//            }
//        }).start();
//    }
//
//    @FXML
//    private void sendMessage() {
//        try {
//            String msg = inputField.getText().trim();
//            if (out != null && !msg.isEmpty()) {
//                out.writeUTF(msg);
//                out.flush();
//                chatArea.appendText("Me: " + msg + "\n");
//                inputField.clear();
//            }
//        } catch (IOException e) {
//            chatArea.appendText("Error\n");
//        }
//    }
//}
