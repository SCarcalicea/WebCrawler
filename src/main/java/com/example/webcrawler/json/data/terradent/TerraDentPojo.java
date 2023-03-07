package com.example.webcrawler.json.data.terradent;

import com.fasterxml.jackson.annotation.*;

import javax.annotation.Generated;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "rendered_products_top",
        "rendered_products",
        "rendered_products_bottom",
        "result",
        "label",
        "products",
        "sort_orders",
        "sort_selected",
        "pagination",
        "rendered_facets",
        "rendered_active_filters",
        "js_enabled",
        "current_url"
})
@Generated("jsonschema2pojo")
public class TerraDentPojo {

    @JsonProperty("rendered_products_top")
    @JsonIgnore
    private String renderedProductsTop;
    @JsonProperty("rendered_products")
    @JsonIgnore
    private String renderedProducts;
    @JsonProperty("rendered_products_bottom")
    @JsonIgnore
    private String renderedProductsBottom;
    @JsonProperty("result")
    private Result result;
    @JsonProperty("label")
    private String label;
    @JsonProperty("products")
    private List<Product> products;
    @JsonProperty("sort_orders")
    private List<SortOrder> sortOrders;
    @JsonProperty("sort_selected")
    private String sortSelected;
    @JsonProperty("pagination")
    private Pagination pagination;
    @JsonProperty("rendered_facets")
    private String renderedFacets;
    @JsonProperty("rendered_active_filters")
    private String renderedActiveFilters;
    @JsonProperty("js_enabled")
    private Boolean jsEnabled;
    @JsonProperty("current_url")
    private String currentUrl;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    @JsonProperty("rendered_products_top")
    public String getRenderedProductsTop() {
        return renderedProductsTop;
    }

    @JsonProperty("rendered_products_top")
    public void setRenderedProductsTop(String renderedProductsTop) {
        this.renderedProductsTop = renderedProductsTop;
    }

    @JsonProperty("rendered_products")
    public String getRenderedProducts() {
        return renderedProducts;
    }

    @JsonProperty("rendered_products")
    public void setRenderedProducts(String renderedProducts) {
        this.renderedProducts = renderedProducts;
    }

    @JsonProperty("rendered_products_bottom")
    public String getRenderedProductsBottom() {
        return renderedProductsBottom;
    }

    @JsonProperty("rendered_products_bottom")
    public void setRenderedProductsBottom(String renderedProductsBottom) {
        this.renderedProductsBottom = renderedProductsBottom;
    }

    @JsonProperty("result")
    public Result getResult() {
        return result;
    }

    @JsonProperty("result")
    public void setResult(Result result) {
        this.result = result;
    }

    @JsonProperty("label")
    public String getLabel() {
        return label;
    }

    @JsonProperty("label")
    public void setLabel(String label) {
        this.label = label;
    }

    @JsonProperty("products")
    public List<Product> getProducts() {
        return products;
    }

    @JsonProperty("products")
    public void setProducts(List<Product> products) {
        this.products = products;
    }

    @JsonProperty("sort_orders")
    public List<SortOrder> getSortOrders() {
        return sortOrders;
    }

    @JsonProperty("sort_orders")
    public void setSortOrders(List<SortOrder> sortOrders) {
        this.sortOrders = sortOrders;
    }

    @JsonProperty("sort_selected")
    public String getSortSelected() {
        return sortSelected;
    }

    @JsonProperty("sort_selected")
    public void setSortSelected(String sortSelected) {
        this.sortSelected = sortSelected;
    }

    @JsonProperty("pagination")
    public Pagination getPagination() {
        return pagination;
    }

    @JsonProperty("pagination")
    public void setPagination(Pagination pagination) {
        this.pagination = pagination;
    }

    @JsonProperty("rendered_facets")
    public String getRenderedFacets() {
        return renderedFacets;
    }

    @JsonProperty("rendered_facets")
    public void setRenderedFacets(String renderedFacets) {
        this.renderedFacets = renderedFacets;
    }

    @JsonProperty("rendered_active_filters")
    public String getRenderedActiveFilters() {
        return renderedActiveFilters;
    }

    @JsonProperty("rendered_active_filters")
    public void setRenderedActiveFilters(String renderedActiveFilters) {
        this.renderedActiveFilters = renderedActiveFilters;
    }

    @JsonProperty("js_enabled")
    public Boolean getJsEnabled() {
        return jsEnabled;
    }

    @JsonProperty("js_enabled")
    public void setJsEnabled(Boolean jsEnabled) {
        this.jsEnabled = jsEnabled;
    }

    @JsonProperty("current_url")
    public String getCurrentUrl() {
        return currentUrl;
    }

    @JsonProperty("current_url")
    public void setCurrentUrl(String currentUrl) {
        this.currentUrl = currentUrl;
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