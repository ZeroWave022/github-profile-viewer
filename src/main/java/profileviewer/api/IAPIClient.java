package profileviewer.api;

import java.io.IOException;
import java.net.http.HttpResponse;

public interface IAPIClient {
    public HttpResponse<String> sendGetRequest(String url) throws IOException, InterruptedException;
}
