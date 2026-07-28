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

public class NastimedEngine {

    public static List<Product> searchNastimed(String input) throws IOException {
        String transformedInput = Util.replaceSpaceWithPlus(input);
        String url = "https://www.nastimed.ro/catalog?q=" + transformedInput;
        List<Product> results = new ArrayList<>();
        Document doc = Jsoup.connect(url).get();
        Elements links = doc.getElementsByClass("prod-box");

        if (links.isEmpty()) {
            results.add(Util.createProduct(new URL(url), "Nu s-au gasit produse!!!", "0,0", null, null));
        }

        for (Element onlineProducts : links) {
            try {
                String link = onlineProducts.select("a[href]").first().attributes().get("href");
                String name = onlineProducts.select("a[href]").first().attributes().get("title");
                String price = onlineProducts.getElementsByClass("prod-price text-lg").get(0).text();
                Elements standardPriceEl = onlineProducts.getElementsByClass("prod-price-old text-lg");
                String standardPrice = standardPriceEl.size() == 0 ? price : standardPriceEl.get(0).text();
                results.add(Util.createProduct(new URL(link), name, Util.convertRonToLeu(price), Util.convertRonToLeu(standardPrice), null));
            } catch (Exception e) {
                continue;
            }
        }
        return results;
    }
}
