package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class Doriotdent {

    private Doriotdent(){}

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
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            Document document = Jsoup.parse(response.toString());
            Elements links = document.select("a[href]");

            if(links.isEmpty()) {
                results.add(Util.createProduct(new URL("https://www.doriotdent.ro"), "Nu s-au gasit produse!!!", "0,0"));
            }

            for (Element link : links) {
                Document productPage = Jsoup.connect(link.attr("abs:href")).get();
                Elements prices = productPage.select("bdi");
                if (prices.first() != null) {
                    String name = link.text();
                    String price = productPage.select("bdi").first().text();
                    results.add(Util.createProduct(new URL(link.attr("abs:href")), name, price));
                }
            }
        }

        return results;
    }

}
