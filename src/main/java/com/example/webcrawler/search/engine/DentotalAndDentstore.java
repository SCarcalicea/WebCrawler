package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.DentPojo;
import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class DentotalAndDentstore {

    public static List<Product> searchDentotalAndDentstore(String input) throws IOException {

        String transformedInput = Util.replaceSpaceWithPlus(input);

        List<Product> results = new ArrayList<>();
        List<URL> urls = new ArrayList<>();
        urls.add(new URL("https://www.dentotal.ro/jolisearch?s=" + transformedInput));
        urls.add(new URL("https://www.dentstore.ro/jolisearch?s=" + transformedInput));

        for (URL url : urls) {
            try {
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();

                connection.setRequestProperty("accept", "application/json");

                InputStream responseStream = connection.getInputStream();

                ObjectMapper mapper = new ObjectMapper();
                DentPojo result = mapper.readValue(responseStream, DentPojo.class);

                if(result.getProducts().size() == 0) {
                    results.add(Util.createProduct(url, "Nu s-au gasit produse!!!", "0,0"));
                } else {
                    results.addAll(result.getProducts());
                    // TODO - Add information about the price before the discount.
                }
            } catch (Exception e) {
                results.add(Util.createProduct(url, "Nu s-au gasit produse!!!", "0,0"));
            }
        }
        return results;
    }

}
