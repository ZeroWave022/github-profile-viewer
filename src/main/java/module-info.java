module profileviewer {
    requires javafx.controls;
    requires transitive javafx.graphics;
    requires javafx.fxml;
    requires java.net.http;
    requires com.fasterxml.jackson.databind;

    opens profileviewer to javafx.fxml;
    opens profileviewer.components to javafx.fxml;
    opens profileviewer.controllers to javafx.fxml;
    opens profileviewer.api to com.fasterxml.jackson.databind;

    exports profileviewer;
}
