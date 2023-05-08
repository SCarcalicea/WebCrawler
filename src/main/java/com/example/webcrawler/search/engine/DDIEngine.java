package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.ddi.DDIPojo;
import com.example.webcrawler.json.data.ddi.Result;
import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class DDIEngine {

    private DDIEngine(){}

    public static List<Product> searchDDI(String input) throws IOException {

        String transformedInput = Util.replaceSpaceWithPlus(input);
        String urlString = "https://www.ddi.ro/index.php?route=journal2/search&search=" + transformedInput;

        ObjectMapper mapper = new ObjectMapper();
        InputStream jsonResponse = JSONGetRequest.executeGetJSONResponse(urlString);
        DDIPojo pojoResponse = mapper.readValue(jsonResponse, DDIPojo.class);

        List<Product> results = new ArrayList<>();
        if(pojoResponse.getResults().size() == 0) {
            results.add(Util.createProduct(new URL(urlString), "Nu s-au gasit produse!!!", "0,0", null, null));
        } else {
            for (Result product : pojoResponse.getResults()) {
                Object special = product.getSpecial();
                results.add(Util.createProduct(new URL(product.getUrl()), product.getName(), special == null ? product.getPrice() : special.toString(), product.getPrice(), null));
            }
        }
        return results;
    }

}
