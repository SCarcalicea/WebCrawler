package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import com.example.webcrawler.json.data.poka.PokaPojo;
import com.example.webcrawler.json.data.poka.Suggestion;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class PokaEngine {

    public static List<Product> searchPoka(String input) throws IOException {

        String transformedInput = Util.replaceSpaceWithPlus(input);
        String baseUrl = "https://www.poka.ro/";
        String urlString = baseUrl + "ajax_products_search_v2.php?input=" + transformedInput;

        ObjectMapper mapper = new ObjectMapper();
        InputStream jsonResponse = JSONGetRequest.executeGetJSONResponse(urlString);
        PokaPojo pojoResponse = mapper.readValue(jsonResponse, PokaPojo.class);

        List<Product> results = new ArrayList<>();
        if(pojoResponse.getSuggestions().size() == 0) {
            results.add(Util.createProduct(new URL(urlString), "Nu s-au gasit produse!!!", "0,0", null, null));
        } else {
            for (Suggestion product : pojoResponse.getSuggestions()) {
                results.add(Util.createProduct(new URL(baseUrl + product.getUrl()), product.getUrl(), formatPrice(product.getInfo()), formatPrice(product.getInfo()), null));
            }
        }
        return results;
    }

    private static String formatPrice(String price) {
        return price.substring(price.indexOf("Pret:") + 5, price.indexOf("RON")).trim();
    }
}
