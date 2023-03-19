package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class MediAndDentexEngine {

    private MediAndDentexEngine(){}

    public static List<Product> searchMedidentexim(String input) throws IOException {

        Set<Map.Entry<String, List<String>>> entrySet = generateWebsiteInformation(input).entrySet();
        Map.Entry<String, List<String>> firstEntry = entrySet.iterator().next();
        return searchMedidenteximAndDentex(firstEntry);
    }

    public static List<Product> searchDentex(String input) throws IOException {

        Set<Map.Entry<String, List<String>>> entrySet = generateWebsiteInformation(input).entrySet();
        Map.Entry<String, List<String>> lastEntry = null;
        Iterator<Map.Entry<String, List<String>>> it = entrySet.iterator();
        for (int i = 0; i < entrySet.size(); i++) {
            Map.Entry<String, List<String>> currentEntry = null;
            if (it.hasNext()) {
                currentEntry = it.next();
            }

            if (i == entrySet.size() - 1) {
                lastEntry = currentEntry;
                break;
            }
        }

        if (lastEntry == null) {
            return new ArrayList<>();
        }

        return searchMedidenteximAndDentex(lastEntry);
    }

    public static List<Product> searchMedidenteximAndDentex(Map.Entry<String, List<String>> entry) throws IOException {

        List<Product> results = new ArrayList<>();
        String domain = entry.getKey().substring(0, entry.getKey().indexOf("/tools") + 1);
        URL url = new URL(entry.getKey());
        try {
            URLConnection con = url.openConnection();
            HttpURLConnection http = (HttpURLConnection) con;
            http.setRequestMethod("POST"); // PUT is another valid option
            http.setDoOutput(true);

            String payload = entry.getValue().get(0);
            byte[] out = payload.getBytes(StandardCharsets.UTF_8);
            int length = out.length;

            http.setFixedLengthStreamingMode(length);
            http.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            http.connect();
            try (OutputStream os = http.getOutputStream()) {
                os.write(out);
            }

            InputStreamReader inputStream = new InputStreamReader(http.getInputStream());
            BufferedReader bufferedReader = new BufferedReader(inputStream);
            StringBuilder urlResponse = new StringBuilder();
            int c;
            while ((c = bufferedReader.read()) != -1) {
                urlResponse.append((char) c);
            }

            String codedUrlResponse = urlResponse.toString();
            codedUrlResponse = codedUrlResponse.substring(6, codedUrlResponse.length() - 2);
            codedUrlResponse = codedUrlResponse.replace("\\r\\n", "");
            Properties properties = new Properties();
            StringReader stringReader = new StringReader("decoded= " + codedUrlResponse);
            properties.load(stringReader);

            String decodedHTML = properties.getProperty("decoded");

            Document initialSearchResults = Jsoup.parse(decodedHTML);
            Elements prodLinks = initialSearchResults.select("a[href]");

            if (prodLinks.isEmpty()) {
                results.add(Util.createProduct(url, "Nu s-au gasit produse!!!", "0,0", "0,00"));
            }

            for (Element element : prodLinks) {
                String productLink = element.attributes().get("href");
                if (!productLink.contains("www.")) {
                    productLink = domain + productLink;
                }
                Document doc = Jsoup.connect(productLink).get();


                String link = element.attributes().get("href");
                String finalLink = link.contains("www.") ? link : domain + link;
                String name = doc.select("h1").text();
                String nameVariant = doc.select("h1").get(0).getElementsByClass("variant_name").text();
                Elements divs = doc.select("div.__i").select("span");
                List<Element> priceDiv = new ArrayList<>();
                for (Element divEl : divs) {
                    if (divEl.hasClass("money_expanded")) {
                        priceDiv.add(divEl);
                    }
                }

                if (priceDiv.size() < 1) {
                    continue;
                }

                String price = "0,00";
                String standardPrice = "0,00";
                for (Element items : priceDiv) {
                    Element parentOfParent = items.parent().parent();

                    if (parentOfParent.hasClass("price")) {
                        int size = parentOfParent.children().size();
                        Element oldPrice = parentOfParent.child(0).child(2);
                        Element newPrice = size > 1 ? parentOfParent.child(1).child(2) : null;

                        standardPrice = oldPrice.text();
                        price = newPrice == null ? price : newPrice.text();
                    }

                    Product product = Util.createProduct(new URL(finalLink), name + " | " + nameVariant, price.contains("0,00") ? standardPrice : price, standardPrice.contains("0,00") ? price : standardPrice);
                    if (product.getPrice().contains("0,00") && product.getShowPrice().contains("0,00")) {
                        continue;
                    }
                    if (product.getShowPrice() == null) {
                        continue;
                    }
                    results.add(product);
                }

                break;  // Do not follow the rest of the links because they are repeating.
            }
        } catch (Exception e) {
            results.add(Util.createProduct(new URL(entry.getValue().get(1)), "Nu s-au gasit produse!!!", "0,00", "0,00"));
        }

        if (results.isEmpty()) {
            results.add(Util.createProduct(new URL(entry.getValue().get(1)), "Nu s-au gasit produse!!!", "0,00", "0,00"));
        }

        Set<Product> noDuplicatesBaseOnPrice = new HashSet<>(results);

        return new ArrayList<>(noDuplicatesBaseOnPrice);
    }

    private static Map<String, List<String>> generateWebsiteInformation(String input) {
        Map<String, List<String>> websiteInformation = new HashMap<>();

        List<String> medidenteximProp = new ArrayList<>();
        medidenteximProp.add("{\"Query\":\"" + input + "\",\"SiteID\":71,\"LanguageID\":1,\"ListID\":1867,\"hasVAT\":\"True\",\"Design\":0}");
        medidenteximProp.add("https://www.medidentexim.ro");

        websiteInformation.put(
                "https://www.medidentexim.ro/tools/ws/search.asmx/AdvancedSearchResults",
                medidenteximProp);

        List<String> dentexProp = new ArrayList<>();
        dentexProp.add("{Query: \"" + input + "\", SiteID: 188, LanguageID: 1, ListID: 4131, hasVAT: \"True\", Design: 0}");
        dentexProp.add("https://www.dentex.ro");

        websiteInformation.put(
                "https://www.dentex.ro/tools/ws/search.asmx/AdvancedSearchResults",
                dentexProp);

        return websiteInformation;
    }

}
