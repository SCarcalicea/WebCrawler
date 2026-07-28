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

public class SiteaEngine {

    public static List<Product> searchSitea(String input) throws IOException {
        String transformedInput = Util.replaceSpaceWithHTMLEncoding(input);
        String domain = "https://www.sitea.ro";
        String url = domain + "/s/ka=" + transformedInput + "/h=1/#";
        List<Product> results = new ArrayList<>();
        Document doc = Jsoup.connect(url).get();
        Elements links = doc.getElementsByClass("product");

        if (links.isEmpty()) {
            results.add(Util.createProduct(new URL(url), "Nu s-au gasit produse!!!", "0,0", null, null));
        }

        for (Element onlineProducts : links) {
            try {
                String link = onlineProducts.select("a[href]").first().attributes().get("href");
                String name = onlineProducts.getElementsByClass("product_name").get(0).select("a[href]").get(0).text();
                String price = onlineProducts.getElementsByClass("product_bottom").get(0).getElementsByClass("product_price").text();
                results.add(Util.createProduct(new URL(domain + link), name, price, price, null));
            } catch (Exception e) {
                continue;
            }
        }
        return results;
    }
}
