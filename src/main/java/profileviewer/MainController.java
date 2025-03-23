package profileviewer;

import javafx.fxml.FXML;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

public class MainController {
    @FXML
    private ProgressIndicator progressIndicator;

    @FXML
    private Circle avatar;

    @FXML
    private Text stars;

    @FXML
    private Text publicRepos;

    @FXML
    private Text userLocation; // Couldn't be set to "location" due to a name conflict

    @FXML
    private Text followers;

    @FXML
    private Text following;

    @FXML
    private Text joinedAt;

    @FXML
    private Text email;

    @FXML
    public void initialize() {
        avatar.setFill(new ImagePattern(new Image("https://avatars.githubusercontent.com/u/583231?v=4")));
    }
}
