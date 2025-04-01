package profileviewer.controllers;

import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXML;
import profileviewer.App;

public class MenuController {
    @FXML
    public void start() throws IOException {
        App.setRoot("main");
    }

    @FXML
    public void exit() {
        Platform.exit();
    }
}
