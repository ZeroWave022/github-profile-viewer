package profileviewer.api;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.List;
import java.util.Properties;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class APIClient {
    final private HttpClient client = HttpClient.newHttpClient();
    final private String[] headers;
    final private ObjectMapper mapper = new ObjectMapper();

    public APIClient() throws IOException {
        Properties config = new Properties();
        config.load(getClass().getResourceAsStream("config.properties"));
        String bearerHeader = String.format("Bearer %s", config.getProperty("apiKey"));
        this.headers = new String[] { "Accept", "application/vnd.github+json", "Authorization", bearerHeader };
    }

    public List<Repository> getUserRepos(String user) throws IOException, InterruptedException {
        URI uri = URI.create(String.format("https://api.github.com/users/%s/repos", user));
        HttpRequest request = HttpRequest
                .newBuilder(uri)
                .headers(headers)
                .GET()
                .build();
        HttpResponse<String> response = this.client.send(request, BodyHandlers.ofString());

        return mapper.readValue(response.body(), new TypeReference<List<Repository>>() {
        });
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        APIClient api = new APIClient();

        List<Repository> repos = api.getUserRepos("ZeroWave022");

        System.out.println(repos.get(0));

    }
}
