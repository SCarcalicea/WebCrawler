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
        "type",
        "link",
        "message",
        "pname",
        "cname",
        "crewrite",
        "prewrite",
        "link_rewrite",
        "catid",
        "id_product",
        "id_supplier",
        "id_manufacturer",
        "id_category_default",
        "id_shop_default",
        "id_tax_rules_group",
        "on_sale",
        "online_only",
        "ean13",
        "isbn",
        "upc",
        "mpn",
        "ecotax",
        "quantity",
        "minimal_quantity",
        "low_stock_threshold",
        "low_stock_alert",
        "price",
        "wholesale_price",
        "unity",
        "unit_price_ratio",
        "additional_shipping_cost",
        "reference",
        "supplier_reference",
        "location",
        "width",
        "height",
        "depth",
        "weight",
        "out_of_stock",
        "additional_delivery_times",
        "quantity_discount",
        "customizable",
        "uploadable_files",
        "text_fields",
        "active",
        "redirect_type",
        "id_type_redirected",
        "available_for_order",
        "available_date",
        "show_condition",
        "condition",
        "show_price",
        "indexed",
        "visibility",
        "cache_is_pack",
        "cache_has_attachments",
        "is_virtual",
        "cache_default_attribute",
        "date_add",
        "date_upd",
        "advanced_stock_management",
        "pack_stock_type",
        "state",
        "ERPID",
        "product_type",
        "id_shop",
        "imgid",
        "id_product_attribute",
        "allow_oosp",
        "cover_image_id",
        "category",
        "category_name",
        "attribute_price",
        "price_tax_exc",
        "price_without_reduction",
        "price_without_reduction_without_tax",
        "reduction",
        "reduction_without_tax",
        "specific_prices",
        "quantity_all_versions",
        "id_image",
        "features",
        "attachments",
        "virtual",
        "pack",
        "packItems",
        "nopackprice",
        "customization_required",
        "rate",
        "tax_name",
        "ecotax_rate",
        "classic_pack_price_tax_exc",
        "orderprice",
        "is_ap5_bundle",
        "unit_price",
        "img",
        "feats",
        "price_raw",
        "attributes",
        "results"
})
@Generated("jsonschema2pojo")
public class Product {

    @JsonProperty("type")
    private String type;
    @JsonProperty("link")
    private String link;
    @JsonProperty("message")
    private String message;
    @JsonProperty("pname")
    private String pname;
    @JsonProperty("cname")
    private String cname;
    @JsonProperty("crewrite")
    private String crewrite;
    @JsonProperty("prewrite")
    private String prewrite;
    @JsonProperty("link_rewrite")
    private String linkRewrite;
    @JsonProperty("catid")
    private String catid;
    @JsonProperty("id_product")
    private String idProduct;
    @JsonProperty("id_supplier")
    private String idSupplier;
    @JsonProperty("id_manufacturer")
    private String idManufacturer;
    @JsonProperty("id_category_default")
    private String idCategoryDefault;
    @JsonProperty("id_shop_default")
    private String idShopDefault;
    @JsonProperty("id_tax_rules_group")
    private String idTaxRulesGroup;
    @JsonProperty("on_sale")
    private String onSale;
    @JsonProperty("online_only")
    private String onlineOnly;
    @JsonProperty("ean13")
    private String ean13;
    @JsonProperty("isbn")
    private String isbn;
    @JsonProperty("upc")
    private String upc;
    @JsonProperty("mpn")
    private String mpn;
    @JsonProperty("ecotax")
    private String ecotax;
    @JsonProperty("quantity")
    private Integer quantity;
    @JsonProperty("minimal_quantity")
    private String minimalQuantity;
    @JsonProperty("low_stock_threshold")
    private Object lowStockThreshold;
    @JsonProperty("low_stock_alert")
    private String lowStockAlert;
    @JsonProperty("price")
    private String price;
    @JsonProperty("wholesale_price")
    private Object wholesalePrice;
    @JsonProperty("unity")
    private String unity;
    @JsonProperty("unit_price_ratio")
    private String unitPriceRatio;
    @JsonProperty("additional_shipping_cost")
    private String additionalShippingCost;
    @JsonProperty("reference")
    private String reference;
    @JsonProperty("supplier_reference")
    private Object supplierReference;
    @JsonProperty("location")
    private Object location;
    @JsonProperty("width")
    private String width;
    @JsonProperty("height")
    private String height;
    @JsonProperty("depth")
    private String depth;
    @JsonProperty("weight")
    private String weight;
    @JsonProperty("out_of_stock")
    private String outOfStock;
    @JsonProperty("additional_delivery_times")
    private String additionalDeliveryTimes;
    @JsonProperty("quantity_discount")
    private String quantityDiscount;
    @JsonProperty("customizable")
    private String customizable;
    @JsonProperty("uploadable_files")
    private String uploadableFiles;
    @JsonProperty("text_fields")
    private String textFields;
    @JsonProperty("active")
    private String active;
    @JsonProperty("redirect_type")
    private String redirectType;
    @JsonProperty("id_type_redirected")
    private String idTypeRedirected;
    @JsonProperty("available_for_order")
    private String availableForOrder;
    @JsonProperty("available_date")
    private Object availableDate;
    @JsonProperty("show_condition")
    private String showCondition;
    @JsonProperty("condition")
    private String condition;
    @JsonProperty("show_price")
    private String showPrice;
    @JsonProperty("indexed")
    private String indexed;
    @JsonProperty("visibility")
    private String visibility;
    @JsonProperty("cache_is_pack")
    private String cacheIsPack;
    @JsonProperty("cache_has_attachments")
    private String cacheHasAttachments;
    @JsonProperty("is_virtual")
    private String isVirtual;
    @JsonProperty("cache_default_attribute")
    private String cacheDefaultAttribute;
    @JsonProperty("date_add")
    private String dateAdd;
    @JsonProperty("date_upd")
    private String dateUpd;
    @JsonProperty("advanced_stock_management")
    private String advancedStockManagement;
    @JsonProperty("pack_stock_type")
    private String packStockType;
    @JsonProperty("state")
    private String state;
    @JsonProperty("ERPID")
    private String erpid;
    @JsonProperty("product_type")
    private String productType;
    @JsonProperty("id_shop")
    private String idShop;
    @JsonProperty("imgid")
    private String imgid;
    @JsonProperty("id_product_attribute")
    private String idProductAttribute;
    @JsonProperty("allow_oosp")
    private Integer allowOosp;
    @JsonProperty("cover_image_id")
    private String coverImageId;
    @JsonProperty("category")
    private String category;
    @JsonProperty("category_name")
    private String categoryName;
    @JsonProperty("attribute_price")
    private Integer attributePrice;
    @JsonProperty("price_tax_exc")
    private Double priceTaxExc;
    @JsonProperty("price_without_reduction")
    private Double priceWithoutReduction;
    @JsonProperty("price_without_reduction_without_tax")
    private Double priceWithoutReductionWithoutTax;
    @JsonProperty("reduction")
    private Integer reduction;
    @JsonProperty("reduction_without_tax")
    private Integer reductionWithoutTax;
    @JsonProperty("specific_prices")
    private Boolean specificPrices;
    @JsonProperty("quantity_all_versions")
    private Integer quantityAllVersions;
    @JsonProperty("id_image")
    private String idImage;
    @JsonProperty("features")
    private List<Feature> features;
    @JsonProperty("attachments")
    private List<Object> attachments;
    @JsonProperty("virtual")
    private Integer virtual;
    @JsonProperty("pack")
    private Integer pack;
    @JsonProperty("packItems")
    private List<Object> packItems;
    @JsonProperty("nopackprice")
    private Integer nopackprice;
    @JsonProperty("customization_required")
    private Boolean customizationRequired;
    @JsonProperty("rate")
    private Integer rate;
    @JsonProperty("tax_name")
    private String taxName;
    @JsonProperty("ecotax_rate")
    private Integer ecotaxRate;
    @JsonProperty("classic_pack_price_tax_exc")
    private Double classicPackPriceTaxExc;
    @JsonProperty("orderprice")
    private Double orderprice;
    @JsonProperty("is_ap5_bundle")
    private Boolean isAp5Bundle;
    @JsonProperty("unit_price")
    private Integer unitPrice;
    @JsonProperty("img")
    private String img;
    @JsonProperty("feats")
    private String feats;
    @JsonProperty("price_raw")
    private Double priceRaw;
    @JsonProperty("attributes")
    private Attributes attributes;
    @JsonProperty("results")
    private String results;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    @JsonProperty("type")
    public String getType() {
        return type;
    }

    @JsonProperty("type")
    public void setType(String type) {
        this.type = type;
    }

    @JsonProperty("link")
    public String getLink() {
        return link;
    }

    @JsonProperty("link")
    public void setLink(String link) {
        this.link = link;
    }

    @JsonProperty("message")
    public String getMessage() {
        return message;
    }

    @JsonProperty("message")
    public void setMessage(String message) {
        this.message = message;
    }

    @JsonProperty("pname")
    public String getPname() {
        return pname;
    }

    @JsonProperty("pname")
    public void setPname(String pname) {
        this.pname = pname;
    }

    @JsonProperty("cname")
    public String getCname() {
        return cname;
    }

    @JsonProperty("cname")
    public void setCname(String cname) {
        this.cname = cname;
    }

    @JsonProperty("crewrite")
    public String getCrewrite() {
        return crewrite;
    }

    @JsonProperty("crewrite")
    public void setCrewrite(String crewrite) {
        this.crewrite = crewrite;
    }

    @JsonProperty("prewrite")
    public String getPrewrite() {
        return prewrite;
    }

    @JsonProperty("prewrite")
    public void setPrewrite(String prewrite) {
        this.prewrite = prewrite;
    }

    @JsonProperty("link_rewrite")
    public String getLinkRewrite() {
        return linkRewrite;
    }

    @JsonProperty("link_rewrite")
    public void setLinkRewrite(String linkRewrite) {
        this.linkRewrite = linkRewrite;
    }

    @JsonProperty("catid")
    public String getCatid() {
        return catid;
    }

    @JsonProperty("catid")
    public void setCatid(String catid) {
        this.catid = catid;
    }

    @JsonProperty("id_product")
    public String getIdProduct() {
        return idProduct;
    }

    @JsonProperty("id_product")
    public void setIdProduct(String idProduct) {
        this.idProduct = idProduct;
    }

    @JsonProperty("id_supplier")
    public String getIdSupplier() {
        return idSupplier;
    }

    @JsonProperty("id_supplier")
    public void setIdSupplier(String idSupplier) {
        this.idSupplier = idSupplier;
    }

    @JsonProperty("id_manufacturer")
    public String getIdManufacturer() {
        return idManufacturer;
    }

    @JsonProperty("id_manufacturer")
    public void setIdManufacturer(String idManufacturer) {
        this.idManufacturer = idManufacturer;
    }

    @JsonProperty("id_category_default")
    public String getIdCategoryDefault() {
        return idCategoryDefault;
    }

    @JsonProperty("id_category_default")
    public void setIdCategoryDefault(String idCategoryDefault) {
        this.idCategoryDefault = idCategoryDefault;
    }

    @JsonProperty("id_shop_default")
    public String getIdShopDefault() {
        return idShopDefault;
    }

    @JsonProperty("id_shop_default")
    public void setIdShopDefault(String idShopDefault) {
        this.idShopDefault = idShopDefault;
    }

    @JsonProperty("id_tax_rules_group")
    public String getIdTaxRulesGroup() {
        return idTaxRulesGroup;
    }

    @JsonProperty("id_tax_rules_group")
    public void setIdTaxRulesGroup(String idTaxRulesGroup) {
        this.idTaxRulesGroup = idTaxRulesGroup;
    }

    @JsonProperty("on_sale")
    public String getOnSale() {
        return onSale;
    }

    @JsonProperty("on_sale")
    public void setOnSale(String onSale) {
        this.onSale = onSale;
    }

    @JsonProperty("online_only")
    public String getOnlineOnly() {
        return onlineOnly;
    }

    @JsonProperty("online_only")
    public void setOnlineOnly(String onlineOnly) {
        this.onlineOnly = onlineOnly;
    }

    @JsonProperty("ean13")
    public String getEan13() {
        return ean13;
    }

    @JsonProperty("ean13")
    public void setEan13(String ean13) {
        this.ean13 = ean13;
    }

    @JsonProperty("isbn")
    public String getIsbn() {
        return isbn;
    }

    @JsonProperty("isbn")
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @JsonProperty("upc")
    public String getUpc() {
        return upc;
    }

    @JsonProperty("upc")
    public void setUpc(String upc) {
        this.upc = upc;
    }

    @JsonProperty("mpn")
    public String getMpn() {
        return mpn;
    }

    @JsonProperty("mpn")
    public void setMpn(String mpn) {
        this.mpn = mpn;
    }

    @JsonProperty("ecotax")
    public String getEcotax() {
        return ecotax;
    }

    @JsonProperty("ecotax")
    public void setEcotax(String ecotax) {
        this.ecotax = ecotax;
    }

    @JsonProperty("quantity")
    public Integer getQuantity() {
        return quantity;
    }

    @JsonProperty("quantity")
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @JsonProperty("minimal_quantity")
    public String getMinimalQuantity() {
        return minimalQuantity;
    }

    @JsonProperty("minimal_quantity")
    public void setMinimalQuantity(String minimalQuantity) {
        this.minimalQuantity = minimalQuantity;
    }

    @JsonProperty("low_stock_threshold")
    public Object getLowStockThreshold() {
        return lowStockThreshold;
    }

    @JsonProperty("low_stock_threshold")
    public void setLowStockThreshold(Object lowStockThreshold) {
        this.lowStockThreshold = lowStockThreshold;
    }

    @JsonProperty("low_stock_alert")
    public String getLowStockAlert() {
        return lowStockAlert;
    }

    @JsonProperty("low_stock_alert")
    public void setLowStockAlert(String lowStockAlert) {
        this.lowStockAlert = lowStockAlert;
    }

    @JsonProperty("price")
    public String getPrice() {
        return price;
    }

    @JsonProperty("price")
    public void setPrice(String price) {
        this.price = price;
    }

    @JsonProperty("wholesale_price")
    public Object getWholesalePrice() {
        return wholesalePrice;
    }

    @JsonProperty("wholesale_price")
    public void setWholesalePrice(Object wholesalePrice) {
        this.wholesalePrice = wholesalePrice;
    }

    @JsonProperty("unity")
    public String getUnity() {
        return unity;
    }

    @JsonProperty("unity")
    public void setUnity(String unity) {
        this.unity = unity;
    }

    @JsonProperty("unit_price_ratio")
    public String getUnitPriceRatio() {
        return unitPriceRatio;
    }

    @JsonProperty("unit_price_ratio")
    public void setUnitPriceRatio(String unitPriceRatio) {
        this.unitPriceRatio = unitPriceRatio;
    }

    @JsonProperty("additional_shipping_cost")
    public String getAdditionalShippingCost() {
        return additionalShippingCost;
    }

    @JsonProperty("additional_shipping_cost")
    public void setAdditionalShippingCost(String additionalShippingCost) {
        this.additionalShippingCost = additionalShippingCost;
    }

    @JsonProperty("reference")
    public String getReference() {
        return reference;
    }

    @JsonProperty("reference")
    public void setReference(String reference) {
        this.reference = reference;
    }

    @JsonProperty("supplier_reference")
    public Object getSupplierReference() {
        return supplierReference;
    }

    @JsonProperty("supplier_reference")
    public void setSupplierReference(Object supplierReference) {
        this.supplierReference = supplierReference;
    }

    @JsonProperty("location")
    public Object getLocation() {
        return location;
    }

    @JsonProperty("location")
    public void setLocation(Object location) {
        this.location = location;
    }

    @JsonProperty("width")
    public String getWidth() {
        return width;
    }

    @JsonProperty("width")
    public void setWidth(String width) {
        this.width = width;
    }

    @JsonProperty("height")
    public String getHeight() {
        return height;
    }

    @JsonProperty("height")
    public void setHeight(String height) {
        this.height = height;
    }

    @JsonProperty("depth")
    public String getDepth() {
        return depth;
    }

    @JsonProperty("depth")
    public void setDepth(String depth) {
        this.depth = depth;
    }

    @JsonProperty("weight")
    public String getWeight() {
        return weight;
    }

    @JsonProperty("weight")
    public void setWeight(String weight) {
        this.weight = weight;
    }

    @JsonProperty("out_of_stock")
    public String getOutOfStock() {
        return outOfStock;
    }

    @JsonProperty("out_of_stock")
    public void setOutOfStock(String outOfStock) {
        this.outOfStock = outOfStock;
    }

    @JsonProperty("additional_delivery_times")
    public String getAdditionalDeliveryTimes() {
        return additionalDeliveryTimes;
    }

    @JsonProperty("additional_delivery_times")
    public void setAdditionalDeliveryTimes(String additionalDeliveryTimes) {
        this.additionalDeliveryTimes = additionalDeliveryTimes;
    }

    @JsonProperty("quantity_discount")
    public String getQuantityDiscount() {
        return quantityDiscount;
    }

    @JsonProperty("quantity_discount")
    public void setQuantityDiscount(String quantityDiscount) {
        this.quantityDiscount = quantityDiscount;
    }

    @JsonProperty("customizable")
    public String getCustomizable() {
        return customizable;
    }

    @JsonProperty("customizable")
    public void setCustomizable(String customizable) {
        this.customizable = customizable;
    }

    @JsonProperty("uploadable_files")
    public String getUploadableFiles() {
        return uploadableFiles;
    }

    @JsonProperty("uploadable_files")
    public void setUploadableFiles(String uploadableFiles) {
        this.uploadableFiles = uploadableFiles;
    }

    @JsonProperty("text_fields")
    public String getTextFields() {
        return textFields;
    }

    @JsonProperty("text_fields")
    public void setTextFields(String textFields) {
        this.textFields = textFields;
    }

    @JsonProperty("active")
    public String getActive() {
        return active;
    }

    @JsonProperty("active")
    public void setActive(String active) {
        this.active = active;
    }

    @JsonProperty("redirect_type")
    public String getRedirectType() {
        return redirectType;
    }

    @JsonProperty("redirect_type")
    public void setRedirectType(String redirectType) {
        this.redirectType = redirectType;
    }

    @JsonProperty("id_type_redirected")
    public String getIdTypeRedirected() {
        return idTypeRedirected;
    }

    @JsonProperty("id_type_redirected")
    public void setIdTypeRedirected(String idTypeRedirected) {
        this.idTypeRedirected = idTypeRedirected;
    }

    @JsonProperty("available_for_order")
    public String getAvailableForOrder() {
        return availableForOrder;
    }

    @JsonProperty("available_for_order")
    public void setAvailableForOrder(String availableForOrder) {
        this.availableForOrder = availableForOrder;
    }

    @JsonProperty("available_date")
    public Object getAvailableDate() {
        return availableDate;
    }

    @JsonProperty("available_date")
    public void setAvailableDate(Object availableDate) {
        this.availableDate = availableDate;
    }

    @JsonProperty("show_condition")
    public String getShowCondition() {
        return showCondition;
    }

    @JsonProperty("show_condition")
    public void setShowCondition(String showCondition) {
        this.showCondition = showCondition;
    }

    @JsonProperty("condition")
    public String getCondition() {
        return condition;
    }

    @JsonProperty("condition")
    public void setCondition(String condition) {
        this.condition = condition;
    }

    @JsonProperty("show_price")
    public String getShowPrice() {
        return showPrice;
    }

    @JsonProperty("show_price")
    public void setShowPrice(String showPrice) {
        this.showPrice = showPrice;
    }

    @JsonProperty("indexed")
    public String getIndexed() {
        return indexed;
    }

    @JsonProperty("indexed")
    public void setIndexed(String indexed) {
        this.indexed = indexed;
    }

    @JsonProperty("visibility")
    public String getVisibility() {
        return visibility;
    }

    @JsonProperty("visibility")
    public void setVisibility(String visibility) {
        this.visibility = visibility;
    }

    @JsonProperty("cache_is_pack")
    public String getCacheIsPack() {
        return cacheIsPack;
    }

    @JsonProperty("cache_is_pack")
    public void setCacheIsPack(String cacheIsPack) {
        this.cacheIsPack = cacheIsPack;
    }

    @JsonProperty("cache_has_attachments")
    public String getCacheHasAttachments() {
        return cacheHasAttachments;
    }

    @JsonProperty("cache_has_attachments")
    public void setCacheHasAttachments(String cacheHasAttachments) {
        this.cacheHasAttachments = cacheHasAttachments;
    }

    @JsonProperty("is_virtual")
    public String getIsVirtual() {
        return isVirtual;
    }

    @JsonProperty("is_virtual")
    public void setIsVirtual(String isVirtual) {
        this.isVirtual = isVirtual;
    }

    @JsonProperty("cache_default_attribute")
    public String getCacheDefaultAttribute() {
        return cacheDefaultAttribute;
    }

    @JsonProperty("cache_default_attribute")
    public void setCacheDefaultAttribute(String cacheDefaultAttribute) {
        this.cacheDefaultAttribute = cacheDefaultAttribute;
    }

    @JsonProperty("date_add")
    public String getDateAdd() {
        return dateAdd;
    }

    @JsonProperty("date_add")
    public void setDateAdd(String dateAdd) {
        this.dateAdd = dateAdd;
    }

    @JsonProperty("date_upd")
    public String getDateUpd() {
        return dateUpd;
    }

    @JsonProperty("date_upd")
    public void setDateUpd(String dateUpd) {
        this.dateUpd = dateUpd;
    }

    @JsonProperty("advanced_stock_management")
    public String getAdvancedStockManagement() {
        return advancedStockManagement;
    }

    @JsonProperty("advanced_stock_management")
    public void setAdvancedStockManagement(String advancedStockManagement) {
        this.advancedStockManagement = advancedStockManagement;
    }

    @JsonProperty("pack_stock_type")
    public String getPackStockType() {
        return packStockType;
    }

    @JsonProperty("pack_stock_type")
    public void setPackStockType(String packStockType) {
        this.packStockType = packStockType;
    }

    @JsonProperty("state")
    public String getState() {
        return state;
    }

    @JsonProperty("state")
    public void setState(String state) {
        this.state = state;
    }

    @JsonProperty("ERPID")
    public String getErpid() {
        return erpid;
    }

    @JsonProperty("ERPID")
    public void setErpid(String erpid) {
        this.erpid = erpid;
    }

    @JsonProperty("product_type")
    public String getProductType() {
        return productType;
    }

    @JsonProperty("product_type")
    public void setProductType(String productType) {
        this.productType = productType;
    }

    @JsonProperty("id_shop")
    public String getIdShop() {
        return idShop;
    }

    @JsonProperty("id_shop")
    public void setIdShop(String idShop) {
        this.idShop = idShop;
    }

    @JsonProperty("imgid")
    public String getImgid() {
        return imgid;
    }

    @JsonProperty("imgid")
    public void setImgid(String imgid) {
        this.imgid = imgid;
    }

    @JsonProperty("id_product_attribute")
    public String getIdProductAttribute() {
        return idProductAttribute;
    }

    @JsonProperty("id_product_attribute")
    public void setIdProductAttribute(String idProductAttribute) {
        this.idProductAttribute = idProductAttribute;
    }

    @JsonProperty("allow_oosp")
    public Integer getAllowOosp() {
        return allowOosp;
    }

    @JsonProperty("allow_oosp")
    public void setAllowOosp(Integer allowOosp) {
        this.allowOosp = allowOosp;
    }

    @JsonProperty("cover_image_id")
    public String getCoverImageId() {
        return coverImageId;
    }

    @JsonProperty("cover_image_id")
    public void setCoverImageId(String coverImageId) {
        this.coverImageId = coverImageId;
    }

    @JsonProperty("category")
    public String getCategory() {
        return category;
    }

    @JsonProperty("category")
    public void setCategory(String category) {
        this.category = category;
    }

    @JsonProperty("category_name")
    public String getCategoryName() {
        return categoryName;
    }

    @JsonProperty("category_name")
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    @JsonProperty("attribute_price")
    public Integer getAttributePrice() {
        return attributePrice;
    }

    @JsonProperty("attribute_price")
    public void setAttributePrice(Integer attributePrice) {
        this.attributePrice = attributePrice;
    }

    @JsonProperty("price_tax_exc")
    public Double getPriceTaxExc() {
        return priceTaxExc;
    }

    @JsonProperty("price_tax_exc")
    public void setPriceTaxExc(Double priceTaxExc) {
        this.priceTaxExc = priceTaxExc;
    }

    @JsonProperty("price_without_reduction")
    public Double getPriceWithoutReduction() {
        return priceWithoutReduction;
    }

    @JsonProperty("price_without_reduction")
    public void setPriceWithoutReduction(Double priceWithoutReduction) {
        this.priceWithoutReduction = priceWithoutReduction;
    }

    @JsonProperty("price_without_reduction_without_tax")
    public Double getPriceWithoutReductionWithoutTax() {
        return priceWithoutReductionWithoutTax;
    }

    @JsonProperty("price_without_reduction_without_tax")
    public void setPriceWithoutReductionWithoutTax(Double priceWithoutReductionWithoutTax) {
        this.priceWithoutReductionWithoutTax = priceWithoutReductionWithoutTax;
    }

    @JsonProperty("reduction")
    public Integer getReduction() {
        return reduction;
    }

    @JsonProperty("reduction")
    public void setReduction(Integer reduction) {
        this.reduction = reduction;
    }

    @JsonProperty("reduction_without_tax")
    public Integer getReductionWithoutTax() {
        return reductionWithoutTax;
    }

    @JsonProperty("reduction_without_tax")
    public void setReductionWithoutTax(Integer reductionWithoutTax) {
        this.reductionWithoutTax = reductionWithoutTax;
    }

    @JsonProperty("specific_prices")
    public Boolean getSpecificPrices() {
        return specificPrices;
    }

    @JsonProperty("specific_prices")
    public void setSpecificPrices(Boolean specificPrices) {
        this.specificPrices = specificPrices;
    }

    @JsonProperty("quantity_all_versions")
    public Integer getQuantityAllVersions() {
        return quantityAllVersions;
    }

    @JsonProperty("quantity_all_versions")
    public void setQuantityAllVersions(Integer quantityAllVersions) {
        this.quantityAllVersions = quantityAllVersions;
    }

    @JsonProperty("id_image")
    public String getIdImage() {
        return idImage;
    }

    @JsonProperty("id_image")
    public void setIdImage(String idImage) {
        this.idImage = idImage;
    }

    @JsonProperty("features")
    public List<Feature> getFeatures() {
        return features;
    }

    @JsonProperty("features")
    public void setFeatures(List<Feature> features) {
        this.features = features;
    }

    @JsonProperty("attachments")
    public List<Object> getAttachments() {
        return attachments;
    }

    @JsonProperty("attachments")
    public void setAttachments(List<Object> attachments) {
        this.attachments = attachments;
    }

    @JsonProperty("virtual")
    public Integer getVirtual() {
        return virtual;
    }

    @JsonProperty("virtual")
    public void setVirtual(Integer virtual) {
        this.virtual = virtual;
    }

    @JsonProperty("pack")
    public Integer getPack() {
        return pack;
    }

    @JsonProperty("pack")
    public void setPack(Integer pack) {
        this.pack = pack;
    }

    @JsonProperty("packItems")
    public List<Object> getPackItems() {
        return packItems;
    }

    @JsonProperty("packItems")
    public void setPackItems(List<Object> packItems) {
        this.packItems = packItems;
    }

    @JsonProperty("nopackprice")
    public Integer getNopackprice() {
        return nopackprice;
    }

    @JsonProperty("nopackprice")
    public void setNopackprice(Integer nopackprice) {
        this.nopackprice = nopackprice;
    }

    @JsonProperty("customization_required")
    public Boolean getCustomizationRequired() {
        return customizationRequired;
    }

    @JsonProperty("customization_required")
    public void setCustomizationRequired(Boolean customizationRequired) {
        this.customizationRequired = customizationRequired;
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

    @JsonProperty("ecotax_rate")
    public Integer getEcotaxRate() {
        return ecotaxRate;
    }

    @JsonProperty("ecotax_rate")
    public void setEcotaxRate(Integer ecotaxRate) {
        this.ecotaxRate = ecotaxRate;
    }

    @JsonProperty("classic_pack_price_tax_exc")
    public Double getClassicPackPriceTaxExc() {
        return classicPackPriceTaxExc;
    }

    @JsonProperty("classic_pack_price_tax_exc")
    public void setClassicPackPriceTaxExc(Double classicPackPriceTaxExc) {
        this.classicPackPriceTaxExc = classicPackPriceTaxExc;
    }

    @JsonProperty("orderprice")
    public Double getOrderprice() {
        return orderprice;
    }

    @JsonProperty("orderprice")
    public void setOrderprice(Double orderprice) {
        this.orderprice = orderprice;
    }

    @JsonProperty("is_ap5_bundle")
    public Boolean getIsAp5Bundle() {
        return isAp5Bundle;
    }

    @JsonProperty("is_ap5_bundle")
    public void setIsAp5Bundle(Boolean isAp5Bundle) {
        this.isAp5Bundle = isAp5Bundle;
    }

    @JsonProperty("unit_price")
    public Integer getUnitPrice() {
        return unitPrice;
    }

    @JsonProperty("unit_price")
    public void setUnitPrice(Integer unitPrice) {
        this.unitPrice = unitPrice;
    }

    @JsonProperty("img")
    public String getImg() {
        return img;
    }

    @JsonProperty("img")
    public void setImg(String img) {
        this.img = img;
    }

    @JsonProperty("feats")
    public String getFeats() {
        return feats;
    }

    @JsonProperty("feats")
    public void setFeats(String feats) {
        this.feats = feats;
    }

    @JsonProperty("price_raw")
    public Double getPriceRaw() {
        return priceRaw;
    }

    @JsonProperty("price_raw")
    public void setPriceRaw(Double priceRaw) {
        this.priceRaw = priceRaw;
    }

    @JsonProperty("attributes")
    public Attributes getAttributes() {
        return attributes;
    }

    @JsonProperty("attributes")
    public void setAttributes(Attributes attributes) {
        this.attributes = attributes;
    }

    @JsonProperty("results")
    public String getResults() {
        return results;
    }

    @JsonProperty("results")
    public void setResults(String results) {
        this.results = results;
    }

    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    @JsonAnySetter
    public void setAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
    }

    @Override
    @JsonIgnore
    public boolean equals(Object other) {
        if(other instanceof Product)
        {
            Product temp = (Product) other;
            if(this.getPrice().equals(temp.getPrice()) && this.getShowPrice().equals(temp.getShowPrice()))
                return true;
        }
        return false;
    }

    @Override
    @JsonIgnore
    public int hashCode() {
        return (this.getPrice().hashCode() + this.getShowPrice().hashCode());
    }

}
