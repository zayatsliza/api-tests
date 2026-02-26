package utils;

import java.net.http.HttpClient;

public class WebClientFactory {
    static HttpClient client;

    private WebClientFactory() {

    }

    public static HttpClient create() {
        if (client == null) {
            client = HttpClient.newHttpClient();
        }
        return client;
    }
}
