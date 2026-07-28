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

    // Connection details
    public static final String HOST = "https://sodent.ro";
    public static final String LOGIN_ADMIN = "https://sodent.ro/Hom3dental-4dminx/login.php";
    public static final String SEARCH_PAGES = "https://sodent.ro/Hom3dental-4dminx/produse.php?cuvant=&pid=&producator=&cod=&publicat=2&promotii=2&Submit=Cauta...";

    // You need to add the page number
    public static final String RESULT_PAGE = "https://sodent.ro/Hom3dental-4dminx/produse.php?cuvant=&pid=&cod=&promotii=2&producator=&publicat=2&Submit=Cauta...&pagina=";

    public static final String VARIANTS_PAGE_1 = "https://sodent.ro/Hom3dental-4dminx/produse-stoc.php?cuvant=";
    public static final String VARIANTS_PAGE_2 = "&pid=&producator=&cod=&publicat=2&promotii=2&Submit=Cauta...&stoc=2";

    // Promotions connection details
    public static final String LOGIN_MAIN = "https://sodent.ro/login.php";

    public static final String FAVORITES_PAGE = "https://sodent.ro/wishlist";

    // Promotions connection details
    public static final String USER = "Sorin";
    public static final String[] CONNECTION_DETAILS = {"user1", "Sorin", "password2", "435598", "Login", "Conectare"};
}
