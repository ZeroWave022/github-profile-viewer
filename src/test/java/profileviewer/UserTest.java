package profileviewer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import profileviewer.api.User;

public class UserTest {
    private User user;

    @BeforeEach
    public void initialize() {
        this.user = new User("123", "username", "https://example.com/photo",
                "https://example.com", "Name", "Company",
                "Europe", "email@example.com", 1,
                100, 50, "2025-01-01T10:00:00Z", "2025-02-01T10:00:00Z");
    }

    @Test
    public void testConstructor() {
        User user = new User("123", "username", "https://example.com/photo",
                "https://example.com", "Name", "Company",
                "Europe", "email@example.com", 1,
                100, 50, "2025-01-01T10:00:00Z", "2025-02-01T10:00:00Z");

        assertEquals("123", user.getId());
        assertEquals("username", user.getUsername());
        assertEquals("https://example.com/photo", user.getAvatarUrl());
        assertEquals("https://example.com", user.getUrl());
        assertEquals("Name", user.getName());
        assertEquals("Company", user.getCompany());
        assertEquals("Europe", user.getLocation());
        assertEquals("email@example.com", user.getEmail());
        assertEquals(1, user.getPublicRepos());
        assertEquals(100, user.getFollowers());
        assertEquals(50, user.getFollowing());
        assertEquals("2025-01-01T10:00:00Z", user.getCreatedAt());
        assertEquals("2025-02-01T10:00:00Z", user.getUpdatedAt());
    }

    @Test
    public void testToString() {
        assertEquals(
                "[User: username | Company: Company | Location: Europe | Email: email@example.com | publicRepos: 1 | Followers: 100 | Following: 50 | Joined at: 2025-01-01T10:00:00Z]",
                user.toString());
    }

    @Test
    public void testRawValues() {
        assertEquals(
                "123,username,https://example.com/photo,https://example.com,Name,Company,Europe,email@example.com,1,100,50,2025-01-01T10:00:00Z,2025-02-01T10:00:00Z",
                String.join(",", user.getRawValues()));

        User emptyUser = new User(null, null, null, null, null, null, null, null, null, null, null, null, null);

        // Testing that the saved data is correct according to whether null is allowed
        // to be stored or not
        assertEquals(",,,,,,,,,,,,", String.join(",", emptyUser.getRawValues()));
        assertEquals("null,null,null,null,null,null,null,null,null,null,null,null,null",
                String.join(",", emptyUser.getRawValues(true)));
    }
}
