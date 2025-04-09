package profileviewer.api;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class User {
    private String id, name, company, location, email;

    private Integer followers, following;

    @JsonProperty("login")
    private String username;

    @JsonProperty("avatar_url")
    private String avatarUrl;

    @JsonProperty("html_url")
    private String url;

    @JsonProperty("public_repos")
    private Integer publicRepos;

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    protected User() {
    }

    public User(String id, String username, String avatarUrl, String url,
            String name, String company, String location,
            String email, Integer publicRepos, Integer followers,
            Integer following, String createdAt, String updatedAt) {
        this.id = id;
        this.username = username;
        this.avatarUrl = avatarUrl;
        this.url = url;
        this.name = name;
        this.company = company;
        this.location = location;
        this.email = email;
        this.publicRepos = publicRepos;
        this.followers = followers;
        this.following = following;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return String.format(
                "[User: %s | Company: %s | Location: %s | Email: %s | publicRepos: %d | Followers: %d | Following: %d | Joined at: %s]",
                username, company, location, email, publicRepos, followers, following, createdAt);
    }

    public List<String> getRawValues() {
        return this.getRawValues(false);
    }

    public List<String> getRawValues(boolean canBeNull) {
        List<String> values = Arrays.asList(
                id, username, avatarUrl, url,
                name, company, location,
                email, publicRepos != null ? publicRepos.toString() : null,
                followers != null ? followers.toString() : null,
                following != null ? following.toString() : null, createdAt, updatedAt);

        if (canBeNull)
            return values;
        return values.stream().map(value -> value == null ? "" : value).toList();
    }

    public String getId() {
        return id;
    }

    public String getReadableCreatedAt() {
        if (getCreatedAt() == null)
            return "N/A";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm, dd MMMM yyyy '(UTC)'")
                .withLocale(Locale.of("en", "GB"));
        return ZonedDateTime.parse(getCreatedAt()).format(formatter);
    }

    public String getUsername() {
        return username;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public String getUrl() {
        return url;
    }

    public String getName() {
        return name;
    }

    public String getCompany() {
        return company;
    }

    public String getLocation() {
        return location;
    }

    public String getEmail() {
        return email;
    }

    public Integer getPublicRepos() {
        return publicRepos;
    }

    public Integer getFollowers() {
        return followers;
    }

    public Integer getFollowing() {
        return following;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }
}
