package com.example.webcrawler.service;

import lombok.Builder;

import java.text.DecimalFormat;

@Builder
public class BasicProductDataModel {

    private String furnizor;
    private String website;
    private String denumire;
    private String cautare;
    private String pretStandardCuTVA; // Cu TVA
    private String pretStandardFaraTVA;
    private String pretCuTVA; // Cu TVA
    private String pretFaraTVA;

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

    public String getPretStandardCuTVA() { return pretStandardCuTVA; }

    public void setPretStandardCuTVA(String pretStandardCuTVA) { this.pretStandardCuTVA = pretStandardCuTVA; }

    public String getPretStandardFaraTVA() { return pretStandardFaraTVA; }

    public void setPretStandardFaraTVA(String pretStandardFaraTVA) { this.pretStandardFaraTVA = pretStandardFaraTVA; }

    public String getPretFaraTVA() { return substractTVA(pretFaraTVA).replace(".", ","); }

    public void setPretFaraTVA(String pretFaraTVA) { this.pretFaraTVA = pretFaraTVA; }

    private String formatPrice(String price) {
        if (price.contains("lei")) {
            return price.substring(0, price.indexOf("lei")).trim();
        }
        if (price.contains("Lei")) {
            return price.substring(0, price.indexOf("Lei")).trim();
        }
        return price;
    }

    private String substractTVA(String price) {
        double priceVal = Double.parseDouble(validatePrice(formatPrice(price)));
        DecimalFormat numberFormatter = new DecimalFormat("#.00");
        return String.valueOf(numberFormatter.format(priceVal * 0.81));
    }

    private String validatePrice(String price) {
        String valid = price.trim();
        if (price.contains(".")) {
            valid = valid.replace(".", "");
        }
        if (price.contains(",")) {
            valid = valid.replace(",", ".");
        }
        if (price.contains(" ")) {
            valid = valid.replace(" ", "");
        }
        return valid;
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
