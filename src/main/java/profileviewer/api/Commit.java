package profileviewer.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Commit {
    @JsonProperty("html_url")
    private String url;

    private String sha, message, authorName, date;

    private Boolean verified;

    @JsonProperty("commit")
    private void unpackCommit(JsonNode commit) {
        this.message = commit.get("message").asText();
        this.date = commit.get("author").get("date").asText();
        this.authorName = commit.get("author").get("name").asText();
        this.verified = commit.get("verification").get("verified").asBoolean();
    }

    public String getFullSha() {
        return sha;
    }

    public String getSha() {
        if (sha == null)
            return sha;
        return sha.substring(0, 7);
    }

    public String getMessage() {
        return message;
    }

    public String getUrl() {
        return url;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getDate() {
        return date;
    }

    public Boolean getVerified() {
        return verified;
    }
}
