package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class PlurifarmEngine {

    public static List<Product> searchPlurifarm(String input) throws IOException {
        String transformedInput = Util.replaceSpaceWithPlus(input);
        String url = "https://www.plurifarmdent.ro/catalogsearch/result/?q=" + transformedInput;
        List<Product> results = new ArrayList<>();
        Document doc = Jsoup.connect(url).get();
        Elements links = doc.getElementsByClass("item-inner");

        if (links.isEmpty()) {
            results.add(Util.createProduct(new URL(url), "Nu s-au gasit produse!!!", "0,0", null, null));
        }

        for (Element onlineProducts : links) {
            try {
                String link = onlineProducts.getElementsByClass("product-item-link").first().attributes().get("href");
                String name = onlineProducts.getElementsByClass("product-item-link").first().text();
                String price = onlineProducts.getElementsByClass("price").get(0).text();
                results.add(Util.createProduct(new URL(link), name, Util.convertRonToLeu(price), Util.convertRonToLeu(price), null));
            } catch (Exception e) {
                continue;
            }
        }
        return results;
    }
}
