package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import com.example.webcrawler.service.BasicProductDataModel;

import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Comparator;
import java.util.List;

public class Util {

    private Util(){}

    static Product createProduct(URL url, String name, String price) {
        Product newProduct = new Product();
        newProduct.setLink(url.toString());
        newProduct.setLinkRewrite(name);
        newProduct.setPrice(price);
        return newProduct;
    }

    static String replaceSpaceWithPlus(String input) {
        return input.replaceAll(" ", "+");
    }

    static int getResponseCode(HttpURLConnection con, String POST_PARAMS) throws IOException {
        con.setDoOutput(true);
        OutputStream os = con.getOutputStream();
        os.write(POST_PARAMS.getBytes());
        os.flush();
        os.close();

        return con.getResponseCode();
    }

    public static String validatePrice(String price) {
        String valid = price.trim();
        if (price.contains(".")) {
            valid = valid.replace(".", "");
        }
        if (price.contains(",")) {
            valid = valid.replace(",", ".");
        }
        if (price.contains(" ")) {
            valid = valid.replace(" ", "");
        }
        return valid;
    }

    public static void sortByPrice(List<BasicProductDataModel> products) {
        products.sort(Comparator.comparing(basicProductDataModel -> !basicProductDataModel.isCheapest()));
    }
}
