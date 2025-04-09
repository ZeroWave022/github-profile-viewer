package profileviewer.components;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import profileviewer.api.Repository;

public class RepositoryInfo extends VBox {
    private final VBox container;

    @FXML
    private Text nameText, starText, forksText, languageText;

    public RepositoryInfo(Repository repo) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/profileviewer/repository.fxml"));
        loader.setRoot(this);
        loader.setController(this);
        this.container = loader.load();
        this.setRepo(repo);
    }

    final public void setRepo(Repository repo) {
        nameText.setText(repo.getName() != null ? repo.getName() : "N/A");
        starText.setText(repo.getStargazers().toString());
        forksText.setText("Forks: " + repo.getForks().toString());
        languageText.setText("Language: " + (repo.getLanguage() != null ? repo.getLanguage() : "N/A"));
    }

    public VBox getContainer() {
        return container;
    }
}
