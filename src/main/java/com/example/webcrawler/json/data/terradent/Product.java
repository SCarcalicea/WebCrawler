package com.example.webcrawler.json.data.terradent;

import com.fasterxml.jackson.annotation.*;

import javax.annotation.Generated;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "add_to_cart_url",
        "url",
        "canonical_url",
        "labels",
        "main_variants",
        "id_product",
        "price",
        "reference",
        "active",
        "description_short",
        "link_rewrite",
        "name",
        "manufacturer_name",
        "position",
        "link",
        "rate",
        "tax_name",
        "unit_price",
        "cover",
        "has_discount",
        "discount_type",
        "discount_percentage",
        "discount_percentage_absolute",
        "discount_amount",
        "price_amount",
        "regular_price_amount",
        "regular_price",
        "discount_to_display"
})
@Generated("jsonschema2pojo")
public class Product {

    @JsonProperty("add_to_cart_url")
    private String addToCartUrl;
    @JsonProperty("url")
    private String url;
    @JsonProperty("canonical_url")
    private String canonicalUrl;
    @JsonProperty("labels")
    private Labels labels;
    @JsonProperty("main_variants")
    private List<Object> mainVariants;
    @JsonProperty("id_product")
    private String idProduct;
    @JsonProperty("price")
    private String price;
    @JsonProperty("reference")
    private String reference;
    @JsonProperty("active")
    private String active;
    @JsonProperty("description_short")
    private String descriptionShort;
    @JsonProperty("link_rewrite")
    private String linkRewrite;
    @JsonProperty("name")
    private String name;
    @JsonProperty("manufacturer_name")
    private String manufacturerName;
    @JsonProperty("position")
    private String position;
    @JsonProperty("link")
    private String link;
    @JsonProperty("rate")
    private Integer rate;
    @JsonProperty("tax_name")
    private String taxName;
    @JsonProperty("unit_price")
    private String unitPrice;
    @JsonProperty("cover")
    private Cover cover;
    @JsonProperty("has_discount")
    private Boolean hasDiscount;
    @JsonProperty("discount_type")
    private Object discountType;
    @JsonProperty("discount_percentage")
    private Object discountPercentage;
    @JsonProperty("discount_percentage_absolute")
    private Object discountPercentageAbsolute;
    @JsonProperty("discount_amount")
    private Object discountAmount;
    @JsonProperty("price_amount")
    private Integer priceAmount;
    @JsonProperty("regular_price_amount")
    private Integer regularPriceAmount;
    @JsonProperty("regular_price")
    private String regularPrice;
    @JsonProperty("discount_to_display")
    private Object discountToDisplay;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    @JsonProperty("add_to_cart_url")
    public String getAddToCartUrl() {
        return addToCartUrl;
    }

    @JsonProperty("add_to_cart_url")
    public void setAddToCartUrl(String addToCartUrl) {
        this.addToCartUrl = addToCartUrl;
    }

    @JsonProperty("url")
    public String getUrl() {
        return url;
    }

    @JsonProperty("url")
    public void setUrl(String url) {
        this.url = url;
    }

    @JsonProperty("canonical_url")
    public String getCanonicalUrl() {
        return canonicalUrl;
    }

    @JsonProperty("canonical_url")
    public void setCanonicalUrl(String canonicalUrl) {
        this.canonicalUrl = canonicalUrl;
    }

    @JsonProperty("labels")
    public Labels getLabels() {
        return labels;
    }

    @JsonProperty("labels")
    public void setLabels(Labels labels) {
        this.labels = labels;
    }

    @JsonProperty("main_variants")
    public List<Object> getMainVariants() {
        return mainVariants;
    }

    @JsonProperty("main_variants")
    public void setMainVariants(List<Object> mainVariants) {
        this.mainVariants = mainVariants;
    }

    @JsonProperty("id_product")
    public String getIdProduct() {
        return idProduct;
    }

    @JsonProperty("id_product")
    public void setIdProduct(String idProduct) {
        this.idProduct = idProduct;
    }

    @JsonProperty("price")
    public String getPrice() {
        return price;
    }

    @JsonProperty("price")
    public void setPrice(String price) {
        this.price = price;
    }

    @JsonProperty("reference")
    public String getReference() {
        return reference;
    }

    @JsonProperty("reference")
    public void setReference(String reference) {
        this.reference = reference;
    }

    @JsonProperty("active")
    public String getActive() {
        return active;
    }

    @JsonProperty("active")
    public void setActive(String active) {
        this.active = active;
    }

    @JsonProperty("description_short")
    public String getDescriptionShort() {
        return descriptionShort;
    }

    @JsonProperty("description_short")
    public void setDescriptionShort(String descriptionShort) {
        this.descriptionShort = descriptionShort;
    }

    @JsonProperty("link_rewrite")
    public String getLinkRewrite() {
        return linkRewrite;
    }

    @JsonProperty("link_rewrite")
    public void setLinkRewrite(String linkRewrite) {
        this.linkRewrite = linkRewrite;
    }

    @JsonProperty("name")
    public String getName() {
        return name;
    }

    @JsonProperty("name")
    public void setName(String name) {
        this.name = name;
    }

    @JsonProperty("manufacturer_name")
    public String getManufacturerName() {
        return manufacturerName;
    }

    @JsonProperty("manufacturer_name")
    public void setManufacturerName(String manufacturerName) {
        this.manufacturerName = manufacturerName;
    }

    @JsonProperty("position")
    public String getPosition() {
        return position;
    }

    @JsonProperty("position")
    public void setPosition(String position) {
        this.position = position;
    }

    @JsonProperty("link")
    public String getLink() {
        return link;
    }

    @JsonProperty("link")
    public void setLink(String link) {
        this.link = link;
    }

    @JsonProperty("rate")
    public Integer getRate() {
        return rate;
    }

    @JsonProperty("rate")
    public void setRate(Integer rate) {
        this.rate = rate;
    }

    @JsonProperty("tax_name")
    public String getTaxName() {
        return taxName;
    }

    @JsonProperty("tax_name")
    public void setTaxName(String taxName) {
        this.taxName = taxName;
    }

    @JsonProperty("unit_price")
    public String getUnitPrice() {
        return unitPrice;
    }

    @JsonProperty("unit_price")
    public void setUnitPrice(String unitPrice) {
        this.unitPrice = unitPrice;
    }

    @JsonProperty("cover")
    public Cover getCover() {
        return cover;
    }

    @JsonProperty("cover")
    public void setCover(Cover cover) {
        this.cover = cover;
    }

    @JsonProperty("has_discount")
    public Boolean getHasDiscount() {
        return hasDiscount;
    }

    @JsonProperty("has_discount")
    public void setHasDiscount(Boolean hasDiscount) {
        this.hasDiscount = hasDiscount;
    }

    @JsonProperty("discount_type")
    public Object getDiscountType() {
        return discountType;
    }

    @JsonProperty("discount_type")
    public void setDiscountType(Object discountType) {
        this.discountType = discountType;
    }

    @JsonProperty("discount_percentage")
    public Object getDiscountPercentage() {
        return discountPercentage;
    }

    @JsonProperty("discount_percentage")
    public void setDiscountPercentage(Object discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    @JsonProperty("discount_percentage_absolute")
    public Object getDiscountPercentageAbsolute() {
        return discountPercentageAbsolute;
    }

    @JsonProperty("discount_percentage_absolute")
    public void setDiscountPercentageAbsolute(Object discountPercentageAbsolute) {
        this.discountPercentageAbsolute = discountPercentageAbsolute;
    }

    @JsonProperty("discount_amount")
    public Object getDiscountAmount() {
        return discountAmount;
    }

    @JsonProperty("discount_amount")
    public void setDiscountAmount(Object discountAmount) {
        this.discountAmount = discountAmount;
    }

    @JsonProperty("price_amount")
    public Integer getPriceAmount() {
        return priceAmount;
    }

    @JsonProperty("price_amount")
    public void setPriceAmount(Integer priceAmount) {
        this.priceAmount = priceAmount;
    }

    @JsonProperty("regular_price_amount")
    public Integer getRegularPriceAmount() {
        return regularPriceAmount;
    }

    @JsonProperty("regular_price_amount")
    public void setRegularPriceAmount(Integer regularPriceAmount) {
        this.regularPriceAmount = regularPriceAmount;
    }

    @JsonProperty("regular_price")
    public String getRegularPrice() {
        return regularPrice;
    }

    @JsonProperty("regular_price")
    public void setRegularPrice(String regularPrice) {
        this.regularPrice = regularPrice;
    }

    @JsonProperty("discount_to_display")
    public Object getDiscountToDisplay() {
        return discountToDisplay;
    }

    @JsonProperty("discount_to_display")
    public void setDiscountToDisplay(Object discountToDisplay) {
        this.discountToDisplay = discountToDisplay;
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