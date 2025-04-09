package profileviewer.components;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import profileviewer.api.Commit;

public class CommitInfo extends VBox {
    private final VBox container;

    @FXML
    private Text repoText, idText, messageText, verifiedText;

    public CommitInfo(String repoName, Commit commit) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/profileviewer/commit.fxml"));
        loader.setRoot(this);
        loader.setController(this);
        this.container = loader.load();
        this.setCommit(repoName, commit);
    }

    final public void setCommit(String repoName, Commit commit) {
        repoText.setText("In " + repoName);
        idText.setText("Commit ID: " + (commit.getSha() != null ? commit.getSha() : "N/A"));
        messageText.setText("Message: " + (commit.getMessage() != null ? commit.getMessage() : "N/A"));
        verifiedText.setText("Verified: " + (commit.getVerified() ? "Yes" : "No"));
    }

    public VBox getContainer() {
        return container;
    }
}
