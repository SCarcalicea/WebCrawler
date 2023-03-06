package com.example.webcrawler;

import com.example.webcrawler.dentstorero.Example;
import com.example.webcrawler.dentstorero.Product;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class WebService {

    private WebService() {}

    public static List<Product> searchDentotalAndDentstore(String input) throws IOException {

        String transformedInput = input.replaceAll(" ", "+");

        List<Product> results = new ArrayList<>();
        List<URL> urls = new ArrayList<>();
        urls.add(new URL("https://www.dentotal.ro/jolisearch?s=" + transformedInput));
        urls.add(new URL("https://www.dentstore.ro/jolisearch?s=" + transformedInput));

        for (URL url : urls) {
            try {
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();

                connection.setRequestProperty("accept", "application/json");

                InputStream responseStream = connection.getInputStream();

                ObjectMapper mapper = new ObjectMapper();
                Example result = mapper.readValue(responseStream, Example.class);

                if(result.getProducts().size() == 0) {
                    results.add(createProduct(url, "Nu s-au gasit produse!!!", "0,0"));
                } else {
                    results.addAll(result.getProducts());
                    // TODO - Add information about the price before the discount.
                }
            } catch (Exception e) {
                results.add(createProduct(url, "Nu s-au gasit produse!!!", "0,0"));
            }
        }
        return results;
    }

    public static List<Product> searchMedidentexim(String input) throws IOException {

        List<Product> results = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : generateWebsiteInformation(input).entrySet()) {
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
                int c = 0;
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
                        results.add(createProduct(new URL(entry.getValue().get(1)), parts[3], parts[5]));
                    } else {
                        results.add(createProduct(new URL(entry.getValue().get(1)), parts[2], parts[4]));
                    }
                }
            } catch (Exception e) {
                results.add(createProduct(new URL(entry.getValue().get(1)), "Nu s-au gasit produse!!!", "0,0"));
            }
        }
        return results;
    }

    public static List<Product> searchSodent(String input) throws IOException {

        List<Product> results = new ArrayList<>();
        String transformedInput = input.replaceAll(" ", "+");
        URL url = new URL("https://www.sodent.ro/autosuggest.php");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");

        String POST_PARAMS = "queryString=" + transformedInput;

        // For POST only - START
        con.setDoOutput(true);
        OutputStream os = con.getOutputStream();
        os.write(POST_PARAMS.getBytes());
        os.flush();
        os.close();
        // For POST only - END

        int responseCode = con.getResponseCode();
        System.out.println("POST Response Code :: " + responseCode);

        if (responseCode == HttpURLConnection.HTTP_OK) { //success
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuffer response = new StringBuffer();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            if(response.length() < 10) {
                results.add(createProduct(new URL("https://www.sodent.ro"), "Nu s-au gasit produse!!!", "0,0"));
                return results;
            }

            List<String> products = new ArrayList<>();
            String decodedHTML = response.toString();
            try {
                for (int i = 0; i < 100; i++) {
                    int firstPosition = decodedHTML.indexOf("<li");
                    int lastPosition  = decodedHTML.indexOf("<li", firstPosition + 3);

                    String htmlProduct = decodedHTML.substring(firstPosition, lastPosition);
                    products.add(htmlProduct);
                    decodedHTML = decodedHTML.substring(lastPosition);
                }
            } catch (Exception e) {
                products.add(decodedHTML);
            }

            for (String html : products) {
                String result = html.replaceAll("<[^>]*>", "").trim();
                String[] parts = result.split("\\s{3,}");
                results.add(createProduct(new URL("https://www.sodent.ro"), parts[parts.length - 2], parts[parts.length - 1]));
            }

        } else {
            results.add(createProduct(new URL("https://www.sodent.ro"), "Nu s-au gasit produse!!!", "0,0"));
        }

        return results;
    }

    public static List<Product> searchDoriotdent(String input) throws IOException {
        List<Product> results = new ArrayList<>();
        String transformedInput = input.replaceAll(" ", "+");
        URL url = new URL("https://www.doriotdent.ro/wp-admin/admin-ajax.php");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");

        String POST_PARAMS = "s=" + transformedInput + "&action=relevanssi_live_search&rlvquery=" + transformedInput + "&origin_id=2";

        // For POST only - START
        con.setDoOutput(true);
        OutputStream os = con.getOutputStream();
        os.write(POST_PARAMS.getBytes());
        os.flush();
        os.close();
        // For POST only - END

        int responseCode = con.getResponseCode();
        System.out.println("POST Response Code :: " + responseCode);

        if (responseCode == HttpURLConnection.HTTP_OK) {
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuffer response = new StringBuffer();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            Document document = Jsoup.parse(response.toString());
            Elements links = document.select("a[href]");

            if(links.isEmpty()) {
                results.add(createProduct(new URL("https://www.doriotdent.ro"), "Nu s-au gasit produse!!!", "0,0"));
            }

            for (Element link : links) {
                Document productPage = Jsoup.connect(link.attr("abs:href")).get();
                Elements prices = productPage.select("bdi");
                if (prices.first() != null) {
                    String name = link.text();
                    String price = productPage.select("bdi").first().text();
                    results.add(createProduct(new URL(link.attr("abs:href")), name, price));
                }
            }
        }

        return results;
    }

    private static Product createProduct(URL url, String name, String price) {
        Product newProduct = new Product();
        newProduct.setLink(url.toString());
        newProduct.setLinkRewrite(name);
        newProduct.setPrice(price);
        return newProduct;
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
