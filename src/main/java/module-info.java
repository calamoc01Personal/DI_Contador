module org.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens IESDOnoso.Contador to javafx.fxml;
    exports IESDOnoso.Contador;
}
