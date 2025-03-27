package profileviewer.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Repository {
    @JsonProperty("full_name")
    private String name;

    @JsonProperty("html_url")
    private String url;

    @JsonProperty("stargazers_count")
    private Integer stargazers;

    private Integer size;

    @JsonProperty("forks_count")
    private Integer forks;

    private String language;

    @Override
    public String toString() {
        return String.format("[Repository: %s | Stars: %d | Forks: %d | Size: %d kB]", name, stargazers, forks,
                size);
    }

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }

    public Integer getStargazers() {
        return stargazers;
    }

    public Integer getSize() {
        return size;
    }

    public Integer getForks() {
        return forks;
    }

    public String getLanguage() {
        return language;
    }
}
