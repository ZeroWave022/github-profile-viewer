module profileviewer {
    requires javafx.controls;
    requires javafx.fxml;

    opens profileviewer to javafx.fxml;

    exports profileviewer;
}
