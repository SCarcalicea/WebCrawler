package com.example.webcrawler.service;

import com.example.webcrawler.Constants;
import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import com.example.webcrawler.search.engine.*;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

@Service
public class DataService {

    public List<BasicProductDataModel> getBasicProductList(List<String> searchParams, String[] providers) throws IOException {

        String sodentFilter = extractSodentFilter(searchParams);

        List<BasicProductDataModel> products = new ArrayList<>();
        if (searchParams == null || searchParams.size() == 0 || providers == null || providers.length == 0) {
            return new ArrayList<>();
        }


        for (String input : searchParams) {
            List<String> activeProviders = Arrays.asList(providers);
            if (activeProviders.contains(Constants.DENTOTAL)) {
                List<Product> searchDentotal = DentXYZEngine.searchDentotal(input);
                products.addAll(generateProducts(input, searchDentotal));
            }

            if (activeProviders.contains(Constants.DENTSTORE)) {
                List<Product> searchDentstore = DentXYZEngine.searchDentstore(input);
                products.addAll(generateProducts(input, searchDentstore));
            }

            if (activeProviders.contains(Constants.MEDIDENTEXIM)) {
                List<Product> searchMedidentexim = MediAndDentexEngine.searchMedidentexim(input);
                products.addAll(generateProducts(input, searchMedidentexim));
            }

            if (activeProviders.contains(Constants.DENTEX)) {
                List<Product> searchDentex = MediAndDentexEngine.searchDentex(input);
                products.addAll(generateProducts(input, searchDentex));
            }

            if (activeProviders.contains(Constants.SODENT)) {
                List<Product> searchSodent = SodentEngine.searchSodent(input, sodentFilter);
                products.addAll(generateProducts(input, searchSodent));
            }

            if (activeProviders.contains(Constants.DORITODENT)) {
                List<Product> searchDoriotdent = DoriotdentEngine.searchDoriotdent(input);
                products.addAll(generateProducts(input, searchDoriotdent));
            }

            if (activeProviders.contains(Constants.DDI)) {
                List<Product> searchDDI = DDIEngine.searchDDI(input);
                products.addAll(generateProducts(input, searchDDI));
            }

            if (activeProviders.contains(Constants.POKA)) {
                List<Product> searchPoka = PokaEngine.searchPoka(input);
                products.addAll(generateProducts(input, searchPoka));
            }

            if (activeProviders.contains(Constants.TERRADENT)) {
                List<Product> searchTerraDent = TerraEngine.searchTerraDent(input);
                products.addAll(generateProducts(input, searchTerraDent));
            }

            if (activeProviders.contains(Constants.TEHNICALDENT)) {
                List<Product> searchTehnicalDent = TehnicalDent.searchTehnicalDent(input);
                products.addAll(generateProducts(input, searchTehnicalDent));
            }

            if (activeProviders.contains(Constants.NASTIMED)) {
                List<Product> searchNastimed = NastimedEngine.searchNastimed(input);
                products.addAll(generateProducts(input, searchNastimed));
            }

            if (activeProviders.contains(Constants.PLURIFARMDENT)) {
                List<Product> searchPlurifarm = PlurifarmEngine.searchPlurifarm(input);
                products.addAll(generateProducts(input, searchPlurifarm));
            }

            if (activeProviders.contains(Constants.SITEA)) {
                List<Product> searchSiteA = SiteaEngine.searchSitea(input);
                products.addAll(generateProducts(input, searchSiteA));
            }
        }

        return products;
    }

    private static String extractSodentFilter(List<String> searchParams) {
        String sodentFilter = null;
        if (!searchParams.isEmpty() && searchParams.get(0).contains("FILTER_")) {
            sodentFilter = searchParams.get(0).substring(7);
            searchParams.remove(0);
        }
        return sodentFilter;
    }

    private static List<BasicProductDataModel> generateProducts(String input, List<Product> onlineProducts) {
        List<BasicProductDataModel> products = new ArrayList<>();
        for (Product product : onlineProducts) {
            products.add(
                    BasicProductDataModel.builder()
                            .furnizor(product.getLink())
                            .website(product.getLink())
                            .denumire(product.getLinkRewrite())
                            .cautare(input)
                            .pretStandardCuTVA(product.getShowPrice())
                            .pretStandardFaraTVA(product.getShowPrice())
                            .pretCuTVA(product.getPrice())
                            .pretFaraTVA(product.getPrice())
                            .codProdus(product.getIdProduct())
                            .build()
            );
        }
        findCheapestProduct(products);
        return products;
    }

    private static void findCheapestProduct(List<BasicProductDataModel> products) {
        OptionalDouble minimumPrice = products.stream()
                .map(BasicProductDataModel::getPretCuTVA)
                .map(DataService::validatePrice)
                .map(Double::parseDouble)
                .mapToDouble(value -> value)
                .min();

        for (BasicProductDataModel product : products) {
            if (minimumPrice.getAsDouble() == Double.parseDouble(validatePrice(product.getPretCuTVA()))) {
                product.setCheapest(true);
                break;
            }
        }
    }

    private static String validatePrice(String price) {
        return Util.validatePrice(price);
    }
}
