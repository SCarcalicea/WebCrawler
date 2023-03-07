package com.example.webcrawler.json.data.terradent;

import com.fasterxml.jackson.annotation.*;

import javax.annotation.Generated;
import java.util.LinkedHashMap;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "tax_short",
        "tax_long"
})
@Generated("jsonschema2pojo")
public class Labels {

    @JsonProperty("tax_short")
    private String taxShort;
    @JsonProperty("tax_long")
    private String taxLong;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    @JsonProperty("tax_short")
    public String getTaxShort() {
        return taxShort;
    }

    @JsonProperty("tax_short")
    public void setTaxShort(String taxShort) {
        this.taxShort = taxShort;
    }

    @JsonProperty("tax_long")
    public String getTaxLong() {
        return taxLong;
    }

    @JsonProperty("tax_long")
    public void setTaxLong(String taxLong) {
        this.taxLong = taxLong;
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