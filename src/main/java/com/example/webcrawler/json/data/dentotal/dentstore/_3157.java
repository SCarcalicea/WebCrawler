package com.example.webcrawler.json.data.dentotal.dentstore;

import java.util.LinkedHashMap;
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
        "id_attribute",
        "id_attribute_group",
        "name",
        "group",
        "reference",
        "ean13",
        "isbn",
        "upc",
        "mpn"
})
@Generated("jsonschema2pojo")
public class _3157 {

    @JsonProperty("id_attribute")
    private String idAttribute;
    @JsonProperty("id_attribute_group")
    private String idAttributeGroup;
    @JsonProperty("name")
    private String name;
    @JsonProperty("group")
    private String group;
    @JsonProperty("reference")
    private String reference;
    @JsonProperty("ean13")
    private String ean13;
    @JsonProperty("isbn")
    private String isbn;
    @JsonProperty("upc")
    private String upc;
    @JsonProperty("mpn")
    private String mpn;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    @JsonProperty("id_attribute")
    public String getIdAttribute() {
        return idAttribute;
    }

    @JsonProperty("id_attribute")
    public void setIdAttribute(String idAttribute) {
        this.idAttribute = idAttribute;
    }

    @JsonProperty("id_attribute_group")
    public String getIdAttributeGroup() {
        return idAttributeGroup;
    }

    @JsonProperty("id_attribute_group")
    public void setIdAttributeGroup(String idAttributeGroup) {
        this.idAttributeGroup = idAttributeGroup;
    }

    @JsonProperty("name")
    public String getName() {
        return name;
    }

    @JsonProperty("name")
    public void setName(String name) {
        this.name = name;
    }

    @JsonProperty("group")
    public String getGroup() {
        return group;
    }

    @JsonProperty("group")
    public void setGroup(String group) {
        this.group = group;
    }

    @JsonProperty("reference")
    public String getReference() {
        return reference;
    }

    @JsonProperty("reference")
    public void setReference(String reference) {
        this.reference = reference;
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

    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    @JsonAnySetter
    public void setAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
    }

}
