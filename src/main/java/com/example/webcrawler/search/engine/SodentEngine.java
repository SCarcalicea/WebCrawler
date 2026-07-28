package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SodentEngine {

    private SodentEngine(){}

    public static List<Product> searchSodent(String input, String brandFilter) throws IOException {

        List<Product> results = new ArrayList<>();
        String transformedInput = Util.replaceSpaceWithPlus(input);
        String domain = "https://www.sodent.ro";
        URL url = new URL("https://www.sodent.ro/autosuggest.php");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");

        String POST_PARAMS = "queryString=" + transformedInput;

        if (Util.getResponseCode(con, POST_PARAMS) == HttpURLConnection.HTTP_OK) {
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            if(response.length() < 10) {
                results.add(Util.createProduct(new URL("https://www.sodent.ro"), "Nu s-au gasit produse!!!", "0,00", "0,00", null));
                return results;
            }

            String decodedHTML = response.toString();
            Document searchResults = Jsoup.parse(decodedHTML);
            Elements links = searchResults.select("a[href]");
            if(links.isEmpty()) {
                results.add(Util.createProduct(new URL(domain), "Nu s-au gasit produse!!!", "0,0", "0,00", null));
            }

            for (Element link : links) {
                Document productPage = Jsoup.connect(domain + link.attr("href")).get();
                String name = link.attr("title");
                String pretStandard = productPage.getElementsByClass("coloana2-produs").get(0).getElementsByClass("pretv").text();
                String pret = productPage.getElementsByClass("coloana2-produs").get(0).getElementsByClass("preti").text();
                if (pretStandard != null && pretStandard.isEmpty()) {
                    pretStandard = pret;
                }
                if (name.isEmpty()) {
                    name = link.text();
                }

                String brand = productPage.getElementsByClass("coloana2-produs").get(0).getElementsByClass("text").get(0).text();
                String productCode = SodentAdminEngine.getProductCode(name);
                if (brandFilter == null) {
                    results.add(Util.createProduct(new URL(domain), name, Util.convertRonToLeu(fixPrice(pret)), Util.convertRonToLeu(fixPrice(pretStandard)), productCode));
                    continue;
                }

                if (brand.contains(brandFilter)) {
                    results.add(Util.createProduct(new URL(domain), name, Util.convertRonToLeu(fixPrice(pret)), Util.convertRonToLeu(fixPrice(pretStandard)), productCode));
                }
            }
        } else {
            results.add(Util.createProduct(new URL(domain), "Nu s-au gasit produse!!!", "0,00", "0,00", null));
        }

        Set<Product> removeDuplicates = new HashSet<>(results);

        return new ArrayList<>(removeDuplicates);
    }

    private static String fixPrice(String price) {
        return price.contains(".") ? price.replace(".", ",") : price;
    }
}
