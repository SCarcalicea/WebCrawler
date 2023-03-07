package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class Sodent {

    private Sodent(){}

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
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            if(response.length() < 10) {
                results.add(Util.createProduct(new URL("https://www.sodent.ro"), "Nu s-au gasit produse!!!", "0,0"));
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
                results.add(Util.createProduct(new URL("https://www.sodent.ro"), parts[parts.length - 2], parts[parts.length - 1]));
            }

        } else {
            results.add(Util.createProduct(new URL("https://www.sodent.ro"), "Nu s-au gasit produse!!!", "0,0"));
        }

        return results;
    }

}
