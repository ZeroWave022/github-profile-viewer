package profileviewer.storage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import profileviewer.api.User;

public interface IStorageManager {
    public static final List<String> COLUMN_NAMES = List.of("id", "username", "avatarUrl", "url",
            "name", "company", "location",
            "email", "publicRepos", "followers",
            "following", "createdAt", "updatedAt");

    public void saveUser(User user) throws IOException;

    public List<User> readUsers() throws FileNotFoundException, IOException;
}
