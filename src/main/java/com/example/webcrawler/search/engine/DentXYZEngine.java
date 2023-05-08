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

public class DentXYZEngine {

    public static List<Product> searchDentotal(String input) throws IOException {
        return searchDentotalAndDentstore(input, "https://www.dentotal.ro/jolisearch?s=");
    }

    public static List<Product> searchDentstore(String input) throws IOException {
        return searchDentotalAndDentstore(input, "https://www.dentstore.ro/jolisearch?s=");
    }

    private static List<Product> searchDentotalAndDentstore(String input, String urlString) throws IOException {

        String transformedInput = Util.replaceSpaceWithPlus(input);

        List<Product> results = new ArrayList<>();
        URL url = new URL(urlString + transformedInput);
        try {
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestProperty("accept", "application/json");

            InputStream responseStream = connection.getInputStream();

            ObjectMapper mapper = new ObjectMapper();
            DentPojo result = mapper.readValue(responseStream, DentPojo.class);

            if(result.getProducts().size() == 0) {
                results.add(Util.createProduct(url, "Nu s-au gasit produse!!!", "0,0", null, null));
            } else {
                for (Product product : result.getProducts()) {
                    product.setShowPrice(product.getAdditionalProperties().get("regular_price").toString());
                    results.add(product);
                }
                // TODO - Add information about the price before the discount.
            }
        } catch (Exception e) {
            results.add(Util.createProduct(url, "Nu s-au gasit produse!!!", "0,0", null, null));
        }

        return results;
    }

}
