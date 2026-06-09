package lk.ijse.Controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.*;
import java.net.Socket;

public class ClientController {
    @FXML private TextArea chatArea;
    @FXML private TextField inputField;
    @FXML private Label usernameField;
    @FXML private Button disconnect;
    @FXML private Button send;
    @FXML private Label hidhestbid;

    private DataOutputStream out;
    private String userName;

    public void initialize() {
        connect();
    }

    @FXML
    private void sendUsername() {
        try {
            String un = usernameField.getText().trim();
            if (out != null && !un.isEmpty()) {
                out.writeUTF(un);
                out.flush();
            }
        } catch (IOException e) {
            chatArea.appendText("Error sending message.\n");
        }
    }

    private void connect() {
        new Thread(() -> {
            try {
                Socket socket = new Socket("localhost", 6000);
                DataInputStream in = new DataInputStream(socket.getInputStream());
                out = new DataOutputStream(socket.getOutputStream());
                out.writeUTF(userName);
                out.flush();

                while (true) {
                    String message = in.readUTF();
                    Platform.runLater(() -> chatArea.appendText(message + "\n"));
                }
            } catch (IOException e) {
                Platform.runLater(() -> chatArea.appendText("Not connect to server.\n"));
            }
        }).start();
    }

    @FXML
    private void sendMessage() {
        try {
            String msg = inputField.getText().trim();
            if (out != null && !msg.isEmpty()) {
                out.writeUTF(msg);
                out.flush();
                inputField.clear();
            }
        } catch (IOException e) {
            chatArea.appendText("Error\n");
        }
    }

    @FXML
    private void disconnect() {

    }
}