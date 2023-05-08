package com.example.webcrawler;

import java.util.Arrays;
import java.util.List;

public class Constants {

    public final static String DENTOTAL = "Dentotal";
    public final static String DENTSTORE = "Dentstore";
    public final static String MEDIDENTEXIM = "Medidentexim";
    public final static String DENTEX = "Dentex";
    public final static String SODENT = "Sodent";
    public final static String DORITODENT = "Doriotdent";
    public final static String DDI = "DDI";
    public final static String POKA = "Poka";
    public final static String TERRADENT = "Terradent";
    public final static String TEHNICALDENT = "Tehnicaldent";
    public final static String NASTIMED = "Nastimed";
    public final static String PLURIFARMDENT = "Plurifarmdent";
    public final static String SITEA = "SiteA";

    public static List<String> getAllProviders() {
        return Arrays.asList(
                SODENT,
                DENTSTORE,
                TERRADENT,
                DDI,
                MEDIDENTEXIM,
                POKA,
                DENTOTAL,
                DORITODENT,
                TEHNICALDENT,
                DENTEX,
                PLURIFARMDENT,
                SITEA,
                NASTIMED
        );
    }
}
