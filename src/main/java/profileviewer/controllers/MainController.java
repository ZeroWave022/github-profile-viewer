package profileviewer.controllers;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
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
    private Text username, stars, publicRepos, followers, following, userLocation, company, email, joinedAt;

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
        username.setText(user.getName() != null ? user.getName() : "N/A");
        stars.setText(String.valueOf(repos.stream().mapToInt(r -> r.getStargazers()).sum()));
        publicRepos.setText(user.getPublicRepos() != null ? String.valueOf(user.getPublicRepos()) : "N/A");
        followers.setText(user.getFollowers() != null ? String.valueOf(user.getFollowers()) : "N/A");
        following.setText(user.getFollowing() != null ? String.valueOf(user.getFollowing()) : "N/A");
        userLocation.setText(user.getLocation() != null ? user.getLocation() : "N/A");
        company.setText(user.getCompany() != null ? user.getCompany() : "N/A");
        email.setText(user.getEmail() != null ? String.valueOf(user.getEmail()) : "N/A");
        joinedAt.setText(String.valueOf(user.getReadableCreatedAt()));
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
        List<Map.Entry<String, List<Commit>>> latestCommits = userModel.getLatestCommits();
        this.latestCommitsParent.getChildren().clear();

        if (latestCommits.isEmpty()) {
            Text emptyText = new Text();
            emptyText.setFont(Font.font("system", FontWeight.BOLD, 18));
            emptyText.setText("No commits in personal repositories found");
            this.latestCommitsParent.getChildren().add(emptyText);
            return;
        }

        for (Map.Entry<String, List<Commit>> entry : latestCommits) {
            for (Commit commit : entry.getValue()) {
                this.latestCommitsParent.getChildren().add(new CommitInfo(entry.getKey(), commit));
            }
        }
    }

    public void handleSearch() {
        if (searchField.getText() == null || searchField.getText().isEmpty())
            return;

        try {
            userModel.setUsername(searchField.getText());
        } catch (IOException e) {
            showErrorAlert("API error", "Failed to search for this user.", ButtonType.CLOSE);
            e.printStackTrace();
        } catch (InterruptedException e) {
            showErrorAlert("API error", "HTTP request was interrupted. Please try again.", ButtonType.OK);
            e.printStackTrace();
        } catch (Exception e) {
            showErrorAlert();
            e.printStackTrace();
        }
        this.updateUI();
    }

    public void handleSaveUser() {
        try {
            storageManager.saveUser(userModel.getUser());
        } catch (SecurityException e) {
            showErrorAlert("File system permission error",
                    "Failed to create data folder and/or csv file. Does this app have permissions to save data?",
                    ButtonType.CLOSE);
            e.printStackTrace();
        } catch (IOException e) {
            showErrorAlert("User data saving error", "Failed to save data.", ButtonType.CLOSE);
            e.printStackTrace();
        } catch (Exception e) {
            showErrorAlert();
            e.printStackTrace();
        }
    }

    public void handleLoadUser() {
        try {
            userModel.setUser(storageManager.readUsers().getLast());
            updateUI();
        } catch (FileNotFoundException e) {
            showErrorAlert("File not found", "Failed to find users.csv file.", ButtonType.CLOSE);
            e.printStackTrace();
        } catch (IOException e) {
            showErrorAlert("User data load error", "Failed to read data.", ButtonType.CLOSE);
            e.printStackTrace();
        } catch (InterruptedException e) {
            showErrorAlert("User data load error",
                    "Failed to retrieve user repository data. HTTP request was interrupted. Please try again.",
                    ButtonType.CLOSE);
            e.printStackTrace();

        } catch (Exception e) {
            showErrorAlert();
            e.printStackTrace();
        }
    }

    private void updateUI() {
        try {
            showUserData(userModel.getUser(), userModel.getRepos());
            updateRepositories();
            updateLatestCommits();
        } catch (IOException e) {
            showErrorAlert("API error", "Failed to retrieve data for this user.", ButtonType.CLOSE);
            e.printStackTrace();
        } catch (InterruptedException e) {
            showErrorAlert("API error", "HTTP request was interrupted. Please try again.", ButtonType.OK);
            e.printStackTrace();
        } catch (Exception e) {
            showErrorAlert();
            e.printStackTrace();
        }
    }

    private void showErrorAlert() {
        showErrorAlert("Unknown error",
                "Something went wrong. You may consult the console error log for more details.",
                ButtonType.CLOSE);
    }

    private void showErrorAlert(String header, String content, ButtonType buttonType) {
        Alert alert = new Alert(AlertType.ERROR, content, buttonType);
        alert.setHeaderText(header);
        alert.show();
    }

    @FXML
    public void initialize() throws IOException, InterruptedException {
        this.updateUI();
    }
}
