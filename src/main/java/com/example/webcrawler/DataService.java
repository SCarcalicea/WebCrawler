package com.example.webcrawler;

import com.example.webcrawler.dentstorero.Product;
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
        List<Product> onlineProducts = WebService.searchDentotalAndDentstore(input);
        onlineProducts.addAll(WebService.searchMedidentexim(input));
//        onlineProducts.addAll(WebService.searchSodent(input));
//        onlineProducts.addAll(WebService.searchDoriotdent(input));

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
