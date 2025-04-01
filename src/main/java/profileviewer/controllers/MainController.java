package profileviewer.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import profileviewer.api.Repository;
import profileviewer.api.User;
import profileviewer.components.RepositoryInfo;
import profileviewer.models.UserModel;

public class MainController {
    @FXML
    private ProgressIndicator progressIndicator;

    @FXML
    private Text username, stars, publicRepos, userLocation, followers, following, joinedAt, email;

    @FXML
    private Circle avatar;

    @FXML
    private TextField searchField;

    @FXML
    private Button searchButton;

    @FXML
    private VBox repositoriesParent;

    private final UserModel userModel = new UserModel("octocat");

    private List<RepositoryInfo> repos = new ArrayList<>();

    public MainController() throws IOException, InterruptedException {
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
        userModel.setUsername(searchField.getText());
        showUserData(userModel.getUser(), userModel.getRepos());
        updateRepositories();
    }

    private void updateRepositories() throws IOException {
        repos.clear();

        for (Repository repo : userModel.getRepos()) {
            repos.add(new RepositoryInfo(repo));
        }

        this.repositoriesParent.getChildren().clear();
        this.repositoriesParent.getChildren().addAll(this.repos);
    }

    @FXML
    public void initialize() throws IOException, InterruptedException {
        searchField.setText("octocat");
        showUserData(userModel.getUser(), userModel.getRepos());
        updateRepositories();
    }
}
