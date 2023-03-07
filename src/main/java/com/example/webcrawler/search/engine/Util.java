package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;

import java.net.URL;

public class Util {

    private Util(){}

    public static Product createProduct(URL url, String name, String price) {
        Product newProduct = new Product();
        newProduct.setLink(url.toString());
        newProduct.setLinkRewrite(name);
        newProduct.setPrice(price);
        return newProduct;
    }

}
