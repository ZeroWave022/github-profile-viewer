package profileviewer.api;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class APIClient implements IAPIClient {
    final private HttpClient client = HttpClient.newHttpClient();
    final private String[] headers;
    final private ObjectMapper mapper = new ObjectMapper();

    public APIClient() throws IOException {
        Properties config = new Properties();
        config.load(getClass().getResourceAsStream("config.properties"));
        String bearerHeader = String.format("Bearer %s", config.getProperty("apiKey"));
        this.headers = new String[] { "Accept", "application/vnd.github+json", "Authorization", bearerHeader };
    }

    public HttpResponse<String> sendGetRequest(String url) throws IOException, InterruptedException {
        URI uri = URI.create(url);
        HttpRequest request = HttpRequest
                .newBuilder(uri)
                .headers(headers)
                .GET()
                .build();
        return this.client.send(request, BodyHandlers.ofString());
    }

    public User getUser(String username) throws IOException, InterruptedException {
        HttpResponse<String> response = this.sendGetRequest(String.format("https://api.github.com/users/%s", username));

        return mapper.readValue(response.body(), new TypeReference<User>() {
        });
    }

    public List<Repository> getUserRepos(String username) throws IOException, InterruptedException {
        HttpResponse<String> response = this
                .sendGetRequest(String.format("https://api.github.com/users/%s/repos", username));

        return mapper.readValue(response.body(), new TypeReference<List<Repository>>() {
        });
    }

    public List<Commit> getRepoCommits(String owner, String repo) throws IOException, InterruptedException {
        HttpResponse<String> response = this
                .sendGetRequest(String.format("https://api.github.com/repos/%s/%s/commits", owner, repo));

        try {
            return mapper.readValue(response.body(), new TypeReference<List<Commit>>() {
            });
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        APIClient api = new APIClient();
        String username = "ZeroWave022";

        User user = api.getUser(username);
        List<Repository> repos = api.getUserRepos(username);

        System.out.println(user);
        System.out.println(repos.get(0));
    }
}
