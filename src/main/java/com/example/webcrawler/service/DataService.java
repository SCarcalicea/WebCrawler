package com.example.webcrawler.service;

import com.example.webcrawler.json.data.dentotal.dentstore.Product;
import com.example.webcrawler.search.engine.*;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class DataService {

    public List<BasicProductDataModel> getBasicProductList(String input) throws IOException {

        if (input == null || input.equals("")) {
            return new ArrayList<>();
        }

        List<BasicProductDataModel> products = new ArrayList<>();
        List<Product> onlineProducts = new ArrayList<>();

        onlineProducts.addAll(DentXYZEngine.searchDentotalAndDentstore(input));
        onlineProducts.addAll(MediAndDentexEngine.searchMedidentexim(input));
        onlineProducts.addAll(SodentEngine.searchSodent(input));
        onlineProducts.addAll(DoriotdentEngine.searchDoriotdent(input));
        onlineProducts.addAll(DDIEngine.searchDDI(input));
        onlineProducts.addAll(PokaEngine.searchPoka(input));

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
        return products;
    }

}
