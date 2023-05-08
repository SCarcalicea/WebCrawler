package com.example.webcrawler.search.engine;

import com.example.webcrawler.Constants;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.IOException;
import java.util.Map;

public class SodentAdminEngine {

    public static String getProductCode(String productName) throws IOException {

        String productCode = "";
        // Login
        Connection.Response res = Jsoup.connect(Constants.LOGIN_ADMIN)
                .data(Constants.CONNECTION_DETAILS)
                .method(org.jsoup.Connection.Method.POST)
                .execute();

        //Get coockies
        Map<String, String> loginCookies = res.cookies();
        loginCookies.put("UserAR", Constants.USER);

        //Navigate
        Document doc = Jsoup.connect("https://sodent.ro/Hom3dental-4dminx/produse-stoc.php?cuvant=" + Util.replaceSpaceWithPlus(productName) + "&pid=&producator=&cod=&publicat=2&promotii=2&Submit=Cauta...&stoc=2")
                .cookies(loginCookies)
                .get();

        if (doc != null) {
            try {
                productCode = doc.getElementsByClass("p15").get(1).text();
            } catch (Exception e) {
                try {
                    String correctedNamig = productName.substring(3, productName.indexOf("</b>"));
                    doc = Jsoup.connect("https://sodent.ro/Hom3dental-4dminx/produse-stoc.php?cuvant=" + Util.replaceSpaceWithPlus(correctedNamig) + "&pid=&producator=&cod=&publicat=2&promotii=2&Submit=Cauta...&stoc=2")
                            .cookies(loginCookies)
                            .get();

                    productCode = doc.getElementsByClass("p15").get(1).text();
                } catch (Exception ex) {
                    System.out.println("EROARE: Nu am putut extrage codul de produs pentru produsul:" + productName);
                    productCode = "";
                }
            }
        }
        return productCode;
    }
}