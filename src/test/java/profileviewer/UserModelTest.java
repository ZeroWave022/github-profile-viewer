package profileviewer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import profileviewer.api.APIClient;
import profileviewer.api.Commit;
import profileviewer.api.Repository;
import profileviewer.api.User;
import profileviewer.models.UserModel;

@ExtendWith(MockitoExtension.class)
public class UserModelTest {
    @Mock
    APIClient client;
    UserModel userModel;
    ObjectMapper mapper = new ObjectMapper();

    User mockUser1, mockUser2;
    List<Repository> mockUserRepos1, mockUserRepos2;
    List<Commit> mockRepoCommits;

    private String loadMockData(String pathString) throws IOException, URISyntaxException {
        Path userReposPath = Paths.get(getClass().getResource(pathString).toURI());
        return new String(Files.readAllBytes(userReposPath));
    }

    @BeforeEach
    public void initialize() throws IOException, InterruptedException, URISyntaxException {
        String mockUserData1 = loadMockData("/profileviewer/mock/user-1.json");
        String mockUserRepos1 = loadMockData("/profileviewer/mock/user-repos-1.json");
        String mockUserData2 = loadMockData("/profileviewer/mock/user-2.json");
        String mockUserRepos2 = loadMockData("/profileviewer/mock/user-repos-2.json");
        String mockRepoCommits = loadMockData("/profileviewer/mock/repo-commits.json");

        this.mockUser1 = mapper.readValue(mockUserData1, new TypeReference<User>() {
        });
        this.mockUser2 = mapper.readValue(mockUserData2, new TypeReference<User>() {
        });
        this.mockUserRepos1 = mapper.readValue(mockUserRepos1, new TypeReference<List<Repository>>() {
        });
        this.mockUserRepos2 = mapper.readValue(mockUserRepos2, new TypeReference<List<Repository>>() {
        });
        this.mockRepoCommits = mapper.readValue(mockRepoCommits, new TypeReference<List<Commit>>() {
        });

        // When getting user and repos, return the mock data instead.
        // We will later overwrite this with new data to simulate loading a new user.
        Mockito.when(this.client.getUser(anyString()))
                .thenReturn(this.mockUser1);
        Mockito.when(this.client.getUserRepos(anyString()))
                .thenReturn(this.mockUserRepos1);

        userModel = new UserModel("octocat", this.client);
    }

    @Test
    public void testConstructor() throws IOException, InterruptedException {
        assertEquals("octocat", userModel.getUsername());
        assertTrue(userModel.getUser() instanceof User);
        assertTrue(userModel.getRepos() instanceof List<Repository>);
    }

    @Test
    public void testLatestCommits() throws IOException, InterruptedException {
        Mockito.when(this.client.getRepoCommits(anyString(), anyString()))
                .thenReturn(this.mockRepoCommits);

        List<Map.Entry<String, List<Commit>>> latestCommits = userModel.getLatestCommits();

        assertTrue(latestCommits.stream().allMatch((entry) -> entry.getValue().size() <= 5));

        List<Commit> allCommits = new ArrayList<>();
        latestCommits.stream().forEach((entry) -> allCommits.addAll(entry.getValue()));

        assertTrue(allCommits.stream().allMatch((commit) -> commit.getAuthorName().equals("The Octocat")));
    }

    @Test
    public void testSetUsername() throws IOException, InterruptedException {
        Mockito.when(this.client.getUser(anyString()))
                .thenReturn(mockUser2);
        Mockito.when(this.client.getUserRepos(anyString()))
                .thenReturn(mockUserRepos2);

        userModel.setUsername("ZeroWave022");
        assertEquals("ZeroWave022", userModel.getUsername());
        assertEquals(mockUser2, userModel.getUser());
        assertEquals(mockUserRepos2, userModel.getRepos());
    }

    @Test
    public void testSetUser() throws IOException, InterruptedException {
        Mockito.when(this.client.getUserRepos(anyString()))
                .thenReturn(mockUserRepos2);

        userModel.setUser(mockUser2);
        assertEquals(mockUser2.getUsername(), userModel.getUsername());
        assertEquals(mockUser2, userModel.getUser());
        assertEquals(mockUserRepos2, userModel.getRepos());
    }
}
