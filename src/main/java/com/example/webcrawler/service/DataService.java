package com.example.webcrawler.service;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import com.example.webcrawler.search.engine.*;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;

@Service
public class DataService {

    public List<BasicProductDataModel> getBasicProductList(String input) throws IOException {

        if (input == null || input.equals("")) {
            return new ArrayList<>();
        }

        List<BasicProductDataModel> products = new ArrayList<>();

        List<Product> searchDentotal = DentXYZEngine.searchDentotal(input);
        List<Product> searchDentstore = DentXYZEngine.searchDentstore(input);
        List<Product> searchMedidentexim = MediAndDentexEngine.searchMedidentexim(input);
        List<Product> searchDentex = MediAndDentexEngine.searchDentex(input);
        List<Product> searchSodent = SodentEngine.searchSodent(input);
        List<Product> searchDoriotdent = DoriotdentEngine.searchDoriotdent(input);
        List<Product> searchDDI = DDIEngine.searchDDI(input);
        List<Product> searchPoka = PokaEngine.searchPoka(input);

        products.addAll(generateProducts(input, searchDentotal));
        products.addAll(generateProducts(input, searchDentstore));
        products.addAll(generateProducts(input, searchMedidentexim));
        products.addAll(generateProducts(input, searchDentex));
        products.addAll(generateProducts(input, searchSodent));
        products.addAll(generateProducts(input, searchDoriotdent));
        products.addAll(generateProducts(input, searchDDI));
        products.addAll(generateProducts(input, searchPoka));

        return products;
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
                            .pretCuTVA(product.getPrice())
                            .pretFaraTVA(product.getPrice())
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
