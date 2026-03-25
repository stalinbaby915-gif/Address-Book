module com.example.addressbook.adressbook {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.addressbook.adressbook to javafx.fxml;
    exports com.example.addressbook.adressbook;
}