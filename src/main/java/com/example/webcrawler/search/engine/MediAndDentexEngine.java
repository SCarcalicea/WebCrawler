package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;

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
        URL url = new URL(entry.getKey());
        try {
            URLConnection con = url.openConnection();
            HttpURLConnection http = (HttpURLConnection)con;
            http.setRequestMethod("POST"); // PUT is another valid option
            http.setDoOutput(true);

            String payload = entry.getValue().get(0);
            byte[] out = payload.getBytes(StandardCharsets.UTF_8);
            int length = out.length;

            http.setFixedLengthStreamingMode(length);
            http.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            http.connect();
            try(OutputStream os = http.getOutputStream()) {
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
            codedUrlResponse = codedUrlResponse.substring(6, codedUrlResponse.length()-2);
            codedUrlResponse = codedUrlResponse.replace("\\r\\n", "");
            Properties properties = new Properties();
            StringReader stringReader = new StringReader("decoded= " + codedUrlResponse);
            properties.load(stringReader);

            String decodedHTML = properties.getProperty("decoded");

            decodedHTML = decodedHTML.substring(decodedHTML.indexOf("<div class=\"__e __e1\">") + 22);
            decodedHTML = decodedHTML.substring(decodedHTML.indexOf("<div class=\"__e __e1\">"));
            decodedHTML = decodedHTML.substring(0, decodedHTML.indexOf("<div class=\"search_popup_side\">"));

            List<String> products = new ArrayList<>();
            try {
                for (int i = 1; i < 100; i++) {
                    products.add(decodedHTML.substring(0, decodedHTML.indexOf("<div class=\"__e __e" + i  + "\">")));
                    decodedHTML = decodedHTML.substring(decodedHTML.indexOf("<div class=\"__e __e" + i  + "\">"));
                }
            } catch (Exception e) {
                products.add(decodedHTML);
                products.remove(0);
            }

            for (String html : products) {
                String result = html.replaceAll("<[^>]*>", "").trim();
                String[] parts = result.split("\\s{3,}");
                if (parts[0].contains("%")) {
                    results.add(Util.createProduct(new URL(entry.getValue().get(1)), parts[3], parts[5], null));
                } else {
                    results.add(Util.createProduct(new URL(entry.getValue().get(1)), parts[2], parts[4], null));
                }
            }
        } catch (Exception e) {
            results.add(Util.createProduct(new URL(entry.getValue().get(1)), "Nu s-au gasit produse!!!", "0,0", null));
        }
        return results;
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
