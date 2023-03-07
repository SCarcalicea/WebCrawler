package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("ALL")
public class TerraEngine {

    public static List<Product> searchTerraDent(String input) throws IOException {

        String urlString = "https://www.terradent.ro/cautare";
        URL url = new URL("https://www.terradent.ro/cautare");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");

        String POST_PARAMS = "s=" + Util.replaceSpaceWithPlus(input) + "&resultsPerPage=10";
        List<Product> results = new ArrayList<>();
        if (Util.getResponseCode(con, POST_PARAMS) == HttpURLConnection.HTTP_OK) {

            ObjectMapper mapper = new ObjectMapper();
            // TODO -> Fix this mapping issue
            // JsonParseException: Unexpected character ('<' (code 60))

//            TerraDentPojo pojoResponse = mapper.readValue(con.getInputStream(), TerraDentPojo.class);
//            if(pojoResponse.getProducts().size() == 0) {
//                results.add(Util.createProduct(new URL(urlString), "Nu s-au gasit produse!!!", "0,0"));
//            } else {
//                for (com.example.webcrawler.json.data.terradent.Product product : pojoResponse.getProducts()) {
//                    results.add(Util.createProduct(new URL(product.getUrl()), product.getName(), product.getPrice()));
//                }
//            }
        } else {
            results.add(Util.createProduct(new URL(urlString), "Nu s-au gasit produse!!!", "0,0"));
        }

        return results;
    }

}
