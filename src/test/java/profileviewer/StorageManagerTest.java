package profileviewer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

import profileviewer.api.User;
import profileviewer.storage.StorageManager;

public class StorageManagerTest {
    private StorageManager manager = new StorageManager();
    private User user = new User("123", "username", "https://example.com/photo",
            "https://example.com", "Name", "Company",
            "Europe", "email@example.com", 1,
            100, 50, "2025-01-01T10:00:00Z", "2025-02-01T10:00:00Z");

    @Test
    public void testSaveUser() throws IOException {
        new File("./data/users.csv").delete();

        manager.saveUser(user);

        try (BufferedReader reader = new BufferedReader(new FileReader("./data/users.csv"))) {
            assertEquals(reader.readLine(), String.join(",", StorageManager.COLUMN_NAMES));
            assertEquals(reader.readLine(), String.join(",",
                    "123,username,https://example.com/photo,https://example.com,Name,Company,Europe,email@example.com,1,100,50,2025-01-01T10:00:00Z,2025-02-01T10:00:00Z"));
            assertEquals(reader.readLine(), null);
        } catch (Exception e) {
        }
    }

    @Test
    public void testLoadUser() throws IOException {
        new File("./data").mkdir();
        new File("./data/users.csv").createNewFile();
        String userValues = String.join(",", user.getRawValues());

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("./data/users.csv"))) {
            writer.write(String.join(",", StorageManager.COLUMN_NAMES));
            writer.newLine();
            writer.write(userValues);
        } catch (Exception e) {
        }

        List<User> users = manager.readUsers();
        assertTrue(users.size() == 1);
        assertEquals(String.join(",", users.get(0).getRawValues()), userValues);
        assertEquals("123", users.get(0).getId());
        assertEquals("username", users.get(0).getUsername());
        assertEquals("https://example.com/photo", users.get(0).getAvatarUrl());
        assertEquals("https://example.com", users.get(0).getUrl());
        assertEquals("Name", users.get(0).getName());
        assertEquals("Company", users.get(0).getCompany());
        assertEquals("Europe", users.get(0).getLocation());
        assertEquals("email@example.com", users.get(0).getEmail());
        assertEquals(1, users.get(0).getPublicRepos());
        assertEquals(100, users.get(0).getFollowers());
        assertEquals(50, users.get(0).getFollowing());
        assertEquals("2025-01-01T10:00:00Z", users.get(0).getCreatedAt());
        assertEquals("2025-02-01T10:00:00Z", users.get(0).getUpdatedAt());
    }
}
