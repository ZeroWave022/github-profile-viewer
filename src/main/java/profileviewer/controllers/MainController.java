package profileviewer.controllers;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import profileviewer.api.Commit;
import profileviewer.api.Repository;
import profileviewer.api.User;
import profileviewer.components.CommitInfo;
import profileviewer.components.RepositoryInfo;
import profileviewer.models.UserModel;
import profileviewer.storage.StorageManager;

public class MainController {
    @FXML
    private Text username, stars, publicRepos, userLocation, followers, following, joinedAt, email;

    @FXML
    private Circle avatar;

    @FXML
    private TextField searchField;

    @FXML
    private VBox repositoriesParent, latestCommitsParent;

    private final UserModel userModel = new UserModel("octocat");

    private final StorageManager storageManager = new StorageManager();

    private final List<RepositoryInfo> repos = new ArrayList<>();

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

    private void updateRepositories() throws IOException {
        repos.clear();

        for (Repository repo : userModel.getRepos()) {
            repos.add(new RepositoryInfo(repo));
        }

        this.repositoriesParent.getChildren().clear();
        if (this.repos.isEmpty()) {
            Text emptyText = new Text();
            emptyText.setFont(Font.font("system", FontWeight.BOLD, 18));
            emptyText.setText("No repositories found");
            this.repositoriesParent.getChildren().add(emptyText);
        } else {
            this.repositoriesParent.getChildren().addAll(this.repos);
        }
    }

    private void updateLatestCommits() throws IOException, InterruptedException {
        HashMap<String, List<Commit>> latestCommits = userModel.getLatestCommits();
        this.latestCommitsParent.getChildren().clear();

        if (latestCommits.isEmpty()) {
            Text emptyText = new Text();
            emptyText.setFont(Font.font("system", FontWeight.BOLD, 18));
            emptyText.setText("No commits in personal repositories found");
            this.latestCommitsParent.getChildren().add(emptyText);
            return;
        }

        for (Map.Entry<String, List<Commit>> entry : latestCommits.entrySet()) {
            for (Commit commit : entry.getValue()) {
                this.latestCommitsParent.getChildren().add(new CommitInfo(entry.getKey(), commit));
            }
        }
    }

    public void handleSearch() {
        try {
            userModel.setUsername(searchField.getText());
        } catch (IOException e) {
            Alert alert = new Alert(AlertType.ERROR, "Failed to search for this user.", ButtonType.CLOSE);
            alert.show();
        } catch (InterruptedException e) {
            Alert alert = new Alert(AlertType.ERROR, "HTTP request was interrupted. Please try again.", ButtonType.OK);
            alert.show();
        }
        this.updateUI();
    }

    public void handleSaveUser() {
        try {
            storageManager.saveUser(userModel.getUser());
        } catch (SecurityException e) {
            Alert alert = new Alert(AlertType.ERROR,
                    "Failed to create data folder and/or csv file. Does this app have permissions to save data?",
                    ButtonType.CLOSE);
            alert.show();
        } catch (IOException e) {
            Alert alert = new Alert(AlertType.ERROR,
                    "Failed to save data.", ButtonType.CLOSE);
            alert.show();
        }
    }

    public void handleLoadUser() {
        try {
            userModel.setUser(storageManager.readUsers().get(0));
            updateUI();
        } catch (FileNotFoundException e) {
            Alert alert = new Alert(AlertType.ERROR,
                    "Failed to find users.csv file.",
                    ButtonType.CLOSE);
            alert.show();
        } catch (InterruptedException e) {
            Alert alert = new Alert(AlertType.ERROR,
                    "Failed to retrieve user repository data.", ButtonType.CLOSE);
            alert.show();
        } catch (IOException e) {
            Alert alert = new Alert(AlertType.ERROR,
                    "Failed to read data.", ButtonType.CLOSE);
            alert.show();
        }
    }

    private void updateUI() {
        try {
            showUserData(userModel.getUser(), userModel.getRepos());
            updateRepositories();
            updateLatestCommits();
        } catch (IOException e) {
            Alert alert = new Alert(AlertType.ERROR, "Failed to retrieve data for this user.", ButtonType.CLOSE);
            alert.show();
        } catch (InterruptedException e) {
            Alert alert = new Alert(AlertType.ERROR, "HTTP request was interrupted. Please try again.", ButtonType.OK);
            alert.show();
        }
    }

    @FXML
    public void initialize() throws IOException, InterruptedException {
        this.updateUI();
    }
}
