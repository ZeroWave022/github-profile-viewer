package profileviewer;

import java.io.IOException;
import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import profileviewer.api.APIClient;
import profileviewer.api.Repository;
import profileviewer.api.User;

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

    private void showUserData(User user, List<Repository> repos) {
        avatar.setFill(new ImagePattern(new Image(user.getAvatarUrl())));
        stars.setText(String.valueOf(repos.stream().mapToInt(r -> r.getStargazers()).sum()));
        publicRepos.setText(String.valueOf(user.getPublicRepos()));
        userLocation.setText(user.getLocation());
        followers.setText(String.valueOf(user.getFollowers()));
        following.setText(String.valueOf(user.getFollowing()));
        joinedAt.setText(String.valueOf(user.getCreatedAt()));
        email.setText(String.valueOf(user.getEmail()));
    }

    @FXML
    public void initialize() throws IOException, InterruptedException {
        APIClient client = new APIClient();
        User octocat = client.getUser("octocat");
        List<Repository> repos = client.getUserRepos("octocat");
        showUserData(octocat, repos);
    }
}
