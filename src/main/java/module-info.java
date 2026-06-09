module AuctionSystem {
    requires java.datatransfer;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.controls;

    opens lk.ijse to javafx.fxml;
    exports lk.ijse;
}