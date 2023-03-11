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

@SuppressWarnings("ALL")
public class TerraEngine {

    public static List<Product> searchTerraDent(String input) throws IOException {

        String transformedInput = Util.replaceSpaceWithPlus(input);
        String url = "https://www.terradent.ro/cautare?controller=search&s=" + input;
        Document doc = Jsoup.connect(url).get();
        Elements links = doc.getElementsByTag("article");

        List<Product> results = new ArrayList<>();
        if (links.isEmpty()) {
            results.add(Util.createProduct(new URL(url), "Nu s-au gasit produse!!!", "0,0"));
        }

        for (Element onlineProducts : links) {
            try {
                String link = onlineProducts.select("a[href]").first().attributes().get("href");
                String name = onlineProducts.getElementsByClass("h3 product-title").get(0).select("a[href]").get(0).text();
                String price = onlineProducts.getElementsByClass("product-price-and-shipping").get(0).getElementsByClass("price").get(0).text();
                results.add(Util.createProduct(new URL(link), name, price));
            } catch (Exception e) {
                continue;
            }
        }

        return results;
    }

}
