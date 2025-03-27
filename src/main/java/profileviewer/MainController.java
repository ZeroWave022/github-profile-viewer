package profileviewer;

import java.io.IOException;
import java.util.List;
import java.util.Properties;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import profileviewer.api.APIClient;
import profileviewer.api.Repository;
import profileviewer.api.User;

public class MainController {
    @FXML
    private ProgressIndicator progressIndicator;

    @FXML
    private Text username;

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
    private TextField searchField;

    @FXML
    private Button searchButton;

    @FXML
    private VBox repositoriesParent;

    private String starSvg;

    private APIClient client = new APIClient();

    public MainController() throws IOException {
    }

    private void showUserData(User user, List<Repository> repos) {
        avatar.setFill(new ImagePattern(new Image(user.getAvatarUrl())));
        username.setText(user.getName());
        stars.setText(String.valueOf(repos.stream().mapToInt(r -> r.getStargazers()).sum()));
        publicRepos.setText(String.valueOf(user.getPublicRepos()));
        userLocation.setText(user.getLocation());
        followers.setText(String.valueOf(user.getFollowers()));
        following.setText(String.valueOf(user.getFollowing()));
        joinedAt.setText(String.valueOf(user.getCreatedAt()));
        email.setText(String.valueOf(user.getEmail()));
    }

    public void handleSearch() throws IOException, InterruptedException {
        String username = searchField.getText();
        User user = client.getUser(username);
        List<Repository> repos = client.getUserRepos(username);
        showUserData(user, repos);
    }

    private void addRepository(Repository repo) {
        VBox container = new VBox(5);
        container.setAlignment(Pos.CENTER);
        Text repoTitle = new Text(repo.getName());
        repoTitle.setFont(Font.font("System", FontWeight.BOLD, 18));
        // container.getChildren().add(repoTitle);
        HBox starsContainer = new HBox(5);
        starsContainer.setAlignment(Pos.CENTER);
        SVGPath star = new SVGPath();
        star.setContent(this.starSvg);
        star.setFill(Paint.valueOf("transparent"));
        star.setStroke(Paint.valueOf("black"));
        star.setStrokeWidth(2);
        Text starText = new Text(repo.getStargazers().toString());
        starsContainer.getChildren().addAll(star, starText);
        container.getChildren().addAll(
                repoTitle,
                starsContainer,
                new Text("Forks: " + repo.getForks().toString()),
                new Text("Language: " + repo.getLanguage()));
        repositoriesParent.getChildren().add(container);
    }

    @FXML
    public void initialize() throws IOException, InterruptedException {
        searchField.setText("octocat");
        User octocat = client.getUser("octocat");
        List<Repository> repos = client.getUserRepos("octocat");
        showUserData(octocat, repos);

        Properties config = new Properties();
        config.load(MainController.class.getResourceAsStream("/profileviewer/svgs.properties"));
        this.starSvg = config.getProperty("starIcon");

        for (Repository repo : repos) {
            this.addRepository(repo);
        }
    }
}
