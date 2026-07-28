package com.example.webcrawler.search.engine;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.*;

public class MediAndDentexEngine {

    private MediAndDentexEngine(){}

    public static List<Product> searchMedidentexim(String input) throws IOException {
        String websiteLink = generateWebsiteLink(input).get(0);
        return searchMedidenteximAndDentex(websiteLink);
    }

    public static List<Product> searchDentex(String input) throws IOException {
        String websiteLink = generateWebsiteLink(input).get(1);
        return searchMedidenteximAndDentex(websiteLink);
    }

    public static List<Product> searchMedidenteximAndDentex(String websiteLink) throws IOException {

        List<Product> results = new ArrayList<>();
        String domain = websiteLink.substring(0, websiteLink.indexOf("/produse") + 1);
        if (websiteLink.contains("medidentexim")) {
            processMedidentexim(websiteLink, results, domain);
        } else {
            processDentex(websiteLink, results, domain);
        }

        return results;
    }

    private static void processDentex(String websiteLink, List<Product> results, String domain) throws MalformedURLException {
        try {
            Document initialSearchResults = Jsoup.connect(websiteLink).get();
            Elements divs = initialSearchResults.select("div.compare-box").parents().get(0).child(1).children();
            if (divs.isEmpty()) {
                results.add(Util.createProduct(new URL(domain), "Nu s-au gasit produse!!!", "0,00", "0,00", null));
            }

            for (Element divEl : divs) {
                if (divs.size() == 1) {
                    Elements divsInternal = initialSearchResults.select("div._tbody").get(0).children();
                    for (int i = 1; i < divsInternal.size(); i++) {

                        Element currentElement = divsInternal.get(i);

                        String variant = currentElement.child(0).child(0).child(1).text();
                        String name = divEl.select("div.desc").get(0).text();
                        String price = currentElement.select("span.money_expanded").text();
                        String standardPrice = price;
                        String link = divEl.select("a[href]").get(0).attr("href");

                        Product product = Util.createProduct(new URL(domain + link), name, price.contains("0,00") ? standardPrice : price, standardPrice.contains("0,00") ? price : standardPrice, null);
                        results.add(product);
                    }
                    break;
                }

                Elements titleAndLinkDiv = divEl.select("a[href]");
                Elements priceDiv = divEl.select("div.price");

                String link = titleAndLinkDiv.get(0).getElementsByAttribute("href").attr("href");
                String name = titleAndLinkDiv.select("h2").text();

                String price = priceDiv.get(0).children().select("div.new_price").select("span.money_expanded").text();
                String standardPrice = priceDiv.get(0).children().select("div.old_price_pre").select("span.money_expanded").text();

                Product product = Util.createProduct(new URL(domain + link), name, price.contains("0,00") ? standardPrice : price, standardPrice.contains("0,00") ? price : standardPrice, null);
                results.add(product);
            }
        } catch (Exception e) {
            results.clear();
            results.add(Util.createProduct(new URL(domain), "Nu s-au gasit produse!!!", "0,00", "0,00", null));
        }
    }

    private static void processMedidentexim(String websiteLink, List<Product> results, String domain) throws MalformedURLException {
        try {
            Document initialSearchResults = Jsoup.connect(websiteLink).get();
            Elements divs = initialSearchResults.select("div.compare-box").parents().get(0).child(1).child(0).children();
            if (divs.isEmpty()) {
                results.add(Util.createProduct(new URL(domain), "Nu s-au gasit produse!!!", "0,00", "0,00", null));
            }

            for (Element divEl : divs) {
                Elements header = divEl.select("div.__h");
                Elements footer = divEl.select("div.__f");

                if (header.size() == 0 && footer.size() == 0) { // Only one product found
                    String name = divs.select("div.desc").get(0).text();
                    String price = divs.select("div.new_price").select("span.money_expanded").text();
                    String standardPrice = price;

                    Product product = Util.createProduct(new URL(websiteLink), name, price.contains("0,00") ? standardPrice : price, standardPrice.contains("0,00") ? price : standardPrice, null);
                    results.add(product);
                    break;
                }

                String name = header.select("div.name").get(0).child(0).child(0).getElementsByAttribute("href").text();
                String productLink = header.select("div.name").get(0).child(0).child(0).getElementsByAttribute("href").attr("href");

                Elements priceDIV = footer.select("div.price").get(0).children().select("div.new_price").select("span.money_expanded");
                Elements standardPrceDIV = footer.select("div.price").get(0).children().select("div.old_price_pre").select("span.money_expanded");
                String price = priceDIV.text();
                String standardPrice = standardPrceDIV.text();

                Product product = Util.createProduct(new URL(domain + productLink), name, price.contains("0,00") ? standardPrice : price, standardPrice.contains("0,00") ? price : standardPrice, null);
                results.add(product);
            }
        } catch (Exception e) {
            results.clear();
            results.add(Util.createProduct(new URL(domain), "Nu s-au gasit produse!!!", "0,00", "0,00", null));
        }
    }

    private static List<String> generateWebsiteLink(String input) {
        List<String> websites = new ArrayList<>();
        websites.add("https://medidentexim.ro/produse/detalii-categorie?cid=-1&q=" + input);
        websites.add("https://www.dentex.ro/produse/categorie?cid=-1&q=" + input);
        return websites;
    }
}