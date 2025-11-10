module com.example.preciodeterreno {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;
    requires org.testng;
    requires junit;


    opens com.example.preciodeterreno to javafx.fxml;
    exports com.example.preciodeterreno;
}