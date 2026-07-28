package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import com.example.webcrawler.service.BasicProductDataModel;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Comparator;
import java.util.List;

public class Util {

    private Util(){}

    static Product createProduct(URL url, String name, String price, String showPrice, String productCode) {
        Product newProduct = new Product();
        newProduct.setLink(url.toString());
        newProduct.setLinkRewrite(name);
        newProduct.setPrice(price);
        newProduct.setShowPrice(showPrice);
        newProduct.setIdProduct(productCode);
        return newProduct;
    }

    static String replaceSpaceWithPlus(String input) {
        return input.replaceAll(" ", "+");
    }

    static String replaceSpaceWithHTMLEncoding(String input) {
        return input.replaceAll(" ", "%20");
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
        if (price == null) return null;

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

    static void processHTML(String url, List<Product> results) throws IOException {
        Document doc = Jsoup.connect(url).get();
        Elements links = doc.getElementsByTag("article");

        if (links.isEmpty()) {
            results.add(Util.createProduct(new URL(url), "Nu s-au gasit produse!!!", "0,0", null, null));
        }

        for (Element onlineProducts : links) {
            try {
                String link = onlineProducts.select("a[href]").first().attributes().get("href");
                String name = onlineProducts.getElementsByClass("h3 product-title").get(0).select("a[href]").get(0).text();
                String price = onlineProducts.getElementsByClass("product-price-and-shipping").get(0).getElementsByClass("price").get(0).text();
                Elements standardPriceTag = onlineProducts.getElementsByClass("product-price-and-shipping").get(0).getElementsByClass("regular-price");
                String standardPrice = standardPriceTag.size() == 0 ? price : standardPriceTag.get(0).text();
                results.add(Util.createProduct(new URL(link), name, price, standardPrice, null));
            } catch (Exception e) {
                continue;
            }
        }
    }

    static String convertRonToLeu(String price) {
        if (price.contains("RON") || price.contains("ron") || price.contains("Ron")) {
            return price.trim().substring(0, price.length() - 3) + "lei";
        } else {
            return price;
        }
    }
}
