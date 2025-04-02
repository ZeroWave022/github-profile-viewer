package profileviewer.models;

import java.io.IOException;
import java.util.List;

import profileviewer.api.APIClient;
import profileviewer.api.Repository;
import profileviewer.api.User;

public class UserModel {
    private final APIClient client = new APIClient();
    private User user;
    private List<Repository> repos;
    private String username;

    public UserModel(String username) throws IOException, InterruptedException {
        this.username = username;
        user = client.getUser(username);
        repos = client.getUserRepos(username);
    }

    public APIClient getClient() {
        return client;
    }

    public User getUser() {
        return user;
    }

    public List<Repository> getRepos() {
        return repos;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) throws IOException, InterruptedException {
        this.username = username;
        this.user = client.getUser(username);
        this.repos = client.getUserRepos(username);
    }

    public void setUser(User newUser) throws IOException, InterruptedException {
        this.user = newUser;
        this.username = newUser.getUsername();
        this.repos = client.getUserRepos(username);
    }
}
