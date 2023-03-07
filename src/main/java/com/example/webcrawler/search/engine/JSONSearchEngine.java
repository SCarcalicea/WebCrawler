package com.example.webcrawler.search.engine;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class JSONSearchEngine {

    private JSONSearchEngine(){}

    public static InputStream executeGetJSONResponse(String urlString) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestProperty("accept", "application/json");
        return connection.getInputStream();
    }
}
