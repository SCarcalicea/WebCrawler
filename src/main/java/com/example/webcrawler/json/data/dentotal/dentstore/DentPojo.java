package com.example.webcrawler.json.data.dentotal.dentstore;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Generated;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "use_rendered_products",
        "products"
})
@Generated("jsonschema2pojo")
public class DentPojo {

    @JsonProperty("use_rendered_products")
    private Boolean useRenderedProducts;
    @JsonProperty("products")
    private List<Product> products;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    @JsonProperty("use_rendered_products")
    public Boolean getUseRenderedProducts() {
        return useRenderedProducts;
    }

    @JsonProperty("use_rendered_products")
    public void setUseRenderedProducts(Boolean useRenderedProducts) {
        this.useRenderedProducts = useRenderedProducts;
    }

    @JsonProperty("products")
    public List<Product> getProducts() {
        return products;
    }

    @JsonProperty("products")
    public void setProducts(List<Product> products) {
        this.products = products;
    }

    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    @JsonAnySetter
    public void setAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
    }

}
