package com.example.webcrawler.service;

import com.example.webcrawler.search.engine.Util;
import lombok.Builder;

import java.io.Serializable;
import java.text.DecimalFormat;

@SuppressWarnings("ALL")
@Builder
public class BasicProductDataModel implements Serializable {

    private String furnizor;
    private String website;
    private String denumire;
    private String cautare;
    private String pretStandardCuTVA; // Cu TVA
    private String pretStandardFaraTVA;
    private String pretCuTVA; // Cu TVA
    private String pretFaraTVA;
    private String codProdus;
    private boolean cheapest;

    public String getFurnizor() {
        return formatLink(furnizor);
    }

    public void setFurnizor(String furnizor) {
        this.furnizor = furnizor;
    }

    public String getWebsite() { return website; }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public String getCautare() {
        return cautare;
    }

    public void setCautare(String cautare) {
        this.cautare = cautare;
    }

    public String getPretCuTVA() { return formatPrice(pretCuTVA); }

    public void setPretCuTVA(String pretCuTVA) {
        this.pretCuTVA = pretCuTVA;
    }

    public String getPretStandardCuTVA() { return formatPrice(pretStandardCuTVA); }

    public void setPretStandardCuTVA(String pretStandardCuTVA) { this.pretStandardCuTVA = pretStandardCuTVA; }

    public String getPretStandardFaraTVA() { return replaceDotIfNeeded(substractTVA(pretStandardFaraTVA)); }

    public void setPretStandardFaraTVA(String pretStandardFaraTVA) { this.pretStandardFaraTVA = pretStandardFaraTVA; }

    public String getPretFaraTVA() { return replaceDotIfNeeded(substractTVA(pretFaraTVA)); }

    public void setPretFaraTVA(String pretFaraTVA) { this.pretFaraTVA = pretFaraTVA; }

    public String getCodProdus() { return codProdus; }
    public void setCodProdus(String codProdus) { this.codProdus = codProdus; }

    public boolean isCheapest() { return cheapest; }

    public void setCheapest(boolean cheapest) { this.cheapest = cheapest; }

    private String formatPrice(String price) {
        if (price == null) {
            return price;
        }
        if (price.contains("lei")) {
            return price.substring(0, price.indexOf("lei")).trim();
        }
        if (price.contains("Lei")) {
            return price.substring(0, price.indexOf("Lei")).trim();
        }
        return price;
    }

    private String replaceDotIfNeeded(String price) {
        if (price != null && price.contains(".")) {
            return price.replace(".", ",");
        }
        return price;
    }

    private String substractTVA(String price) {
        if(price == null) return null;
        double priceVal = Double.parseDouble(Util.validatePrice(formatPrice(price)));
        DecimalFormat numberFormatter = new DecimalFormat("#.00");
        return String.valueOf(numberFormatter.format(priceVal * 0.81));
    }

    private String formatLink(String input) {

        if (input.isEmpty()) {
            return "NUME NEDETECTAT";
        }

        if (input.contains("www.")) {
            return input.substring(input.indexOf("www.") + 4, input.indexOf(".ro")).toUpperCase();
        } else {
            return input.substring(input.indexOf("://") + 3, input.indexOf(".ro")).toUpperCase();
        }
    }
}
