package profileviewer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import profileviewer.api.Commit;
import profileviewer.api.Repository;
import profileviewer.api.User;
import profileviewer.models.UserModel;

public class UserModelTest {
    UserModel userModel;

    @BeforeEach
    public void initialize() throws IOException, InterruptedException {
        userModel = new UserModel("octocat");
        // Wait a second between each test to allow all API requests to go through,
        // and avoid API rate limit
        Thread waitThread = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
        });
        waitThread.start();
        waitThread.join();
    }

    @Test
    public void testConstructor() {
        assertEquals("octocat", userModel.getUsername());
        assertTrue(userModel.getUser() instanceof User);
        assertTrue(userModel.getRepos() instanceof List<Repository>);
    }

    @Test
    public void testLatestCommits() throws IOException, InterruptedException {
        HashMap<String, List<Commit>> latestCommits = userModel.getLatestCommits();

        assertTrue(latestCommits.values().stream().allMatch((commits) -> commits.size() <= 5));

        List<Commit> allCommits = new ArrayList<>();
        latestCommits.values().stream().forEach((commits) -> allCommits.addAll(commits));

        assertTrue(allCommits.stream().allMatch((commit) -> commit.getAuthorName() == "The Octocat"));
    }

    @Test
    public void testSetUsername() throws IOException, InterruptedException {
        User previousUser = userModel.getUser();
        List<Repository> previousRepos = userModel.getRepos();

        userModel.setUsername("ZeroWave022");
        assertEquals("ZeroWave022", userModel.getUsername());
        assertNotEquals(previousUser, userModel.getUser());
        assertNotEquals(previousRepos, userModel.getRepos());
    }

    @Test
    public void testSetUser() throws IOException, InterruptedException {
        User previousUser = userModel.getUser();
        List<Repository> previousRepos = userModel.getRepos();
        User newUser = new User("123", "ZeroWave022", "https://example.com/photo",
                "https://example.com", "Name", "Company",
                "Europe", "email@example.com", 1,
                100, 50, "2025-01-01T10:00:00Z", "2025-02-01T10:00:00Z");

        userModel.setUser(newUser);
        assertEquals(newUser, userModel.getUser());
        assertNotEquals(previousUser.getUsername(), userModel.getUsername());
        assertNotEquals(previousRepos, userModel.getRepos());
    }
}
