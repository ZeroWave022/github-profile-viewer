package profileviewer.models;

import java.io.IOException;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleEntry;

import profileviewer.api.APIClient;
import profileviewer.api.Commit;
import profileviewer.api.Repository;
import profileviewer.api.User;

public class UserModel {
    private APIClient client;

    private String username;

    private User user;

    private List<Repository> repos;

    public UserModel(String username) throws IOException, InterruptedException {
        this(username, new APIClient());
    }

    public UserModel(String username, APIClient client) throws IOException, InterruptedException {
        this.client = client;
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

    public List<Map.Entry<String, List<Commit>>> getLatestCommits() throws IOException, InterruptedException {
        List<Repository> newestRepos = repos
                .stream()
                .sorted((repo1, repo2) -> ZonedDateTime.parse(repo1.getUpdatedAt())
                        .compareTo(ZonedDateTime.parse(repo2.getUpdatedAt())))
                .toList();

        List<Map.Entry<String, List<Commit>>> commits = new ArrayList<>();

        for (Repository repository : newestRepos.subList(0, Math.min(newestRepos.size(), 5))) {
            List<Commit> repoCommits = client.getRepoCommits(username, repository.getName());
            String authorName = this.user.getName() == null ? this.user.getUsername() : this.user.getName();
            List<Commit> newestCommits = repoCommits
                    .stream()
                    .filter((commit) -> commit.getAuthorName().equals(authorName))
                    .sorted((commit1, commit2) -> ZonedDateTime.parse(commit1.getDate())
                            .compareTo(ZonedDateTime.parse(commit2.getDate())))
                    .toList();

            SimpleEntry<String, List<Commit>> newEntry = new SimpleEntry<>(repository.getName(),
                    newestCommits.subList(0, Math.min(newestCommits.size(), 5)));

            commits.add(newEntry);
        }

        return commits;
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
