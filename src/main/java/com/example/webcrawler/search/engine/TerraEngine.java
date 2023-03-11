package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TerraEngine {

    public static List<Product> searchTerraDent(String input) throws IOException {
        String transformedInput = Util.replaceSpaceWithPlus(input);
        String url = "https://www.terradent.ro/cautare?controller=search&s=" + transformedInput;
        List<Product> results = new ArrayList<>();
        Util.processHTML(url, results);
        return results;
    }
}
