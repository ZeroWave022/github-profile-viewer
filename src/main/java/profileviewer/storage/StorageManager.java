package profileviewer.storage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import profileviewer.api.APIClient;
import profileviewer.api.User;

public class StorageManager {
    private static final List<String> COLUMN_NAMES = List.of("id", "username", "avatarUrl", "url",
            "name", "company", "location",
            "email", "publicRepos", "followers",
            "following", "following", "createdAt", "updatedAt");

    public void saveUser(User user) throws IOException {
        File userFile = new File("./data/users.csv");
        userFile.getParentFile().mkdir();
        boolean fileExists = userFile.exists();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(userFile, fileExists))) {
            String userData = String.join(",", user.getRawValues());
            if (!fileExists) {
                writer.write(String.join(",", COLUMN_NAMES));
            }
            writer.newLine();
            writer.write(userData);
        }
    }

    public List<User> readUsers() throws FileNotFoundException, IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader("./data/users.csv"))) {
            List<String> lines = new ArrayList<>(reader.lines().toList());
            lines.remove(0);
            List<User> users = new ArrayList<>();

            for (String line : lines) {
                String[] userData = line.split(",");
                users.add(new User(userData[0], userData[1], userData[2], userData[3], userData[4], userData[5],
                        userData[6], userData[7], Integer.valueOf(userData[8]), Integer.valueOf(userData[9]),
                        Integer.valueOf(userData[10]), userData[11], userData[12]));
            }

            return users;
        }
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        StorageManager manager = new StorageManager();
        APIClient api = new APIClient();
        manager.saveUser(api.getUser("ZeroWave022"));
        System.out.println(manager.readUsers().get(0));
    }
}
