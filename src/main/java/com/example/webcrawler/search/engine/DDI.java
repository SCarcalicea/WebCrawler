package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.ddi.DDIPojo;
import com.example.webcrawler.json.data.ddi.Result;
import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class DDI {

    private DDI(){}

    public static List<Product> searchDDI(String input) throws IOException {

        String transformedInput = input.replaceAll(" ", "+");

        URL url = new URL("https://www.ddi.ro/index.php?route=journal2/search&search=" + transformedInput);

        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setRequestProperty("accept", "application/json");

        InputStream responseStream = connection.getInputStream();

        ObjectMapper mapper = new ObjectMapper();
        DDIPojo pojoResponse = mapper.readValue(responseStream, DDIPojo.class);

        List<Product> results = new ArrayList<>();
        if(pojoResponse.getResults().size() == 0) {
            results.add(Util.createProduct(url, "Nu s-au gasit produse!!!", "0,0"));
        } else {
            for (Result product : pojoResponse.getResults()) {
                results.add(Util.createProduct(new URL(product.getUrl()), product.getName(), product.getPrice()));
            }
        }
        return results;
    }
}
