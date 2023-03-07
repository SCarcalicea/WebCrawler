package com.example.webcrawler.json.data.terradent;

import com.fasterxml.jackson.annotation.*;

import javax.annotation.Generated;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "bySize",
        "small",
        "medium",
        "large",
        "legend",
        "cover",
        "id_image",
        "position",
        "associatedVariants"
})
@Generated("jsonschema2pojo")
public class Cover {

    @JsonProperty("bySize")
    private BySize bySize;
    @JsonProperty("small")
    private Small small;
    @JsonProperty("medium")
    private Medium medium;
    @JsonProperty("large")
    private Large large;
    @JsonProperty("legend")
    private String legend;
    @JsonProperty("cover")
    private String cover;
    @JsonProperty("id_image")
    private String idImage;
    @JsonProperty("position")
    private String position;
    @JsonProperty("associatedVariants")
    private List<Object> associatedVariants;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    @JsonProperty("bySize")
    public BySize getBySize() {
        return bySize;
    }

    @JsonProperty("bySize")
    public void setBySize(BySize bySize) {
        this.bySize = bySize;
    }

    @JsonProperty("small")
    public Small getSmall() {
        return small;
    }

    @JsonProperty("small")
    public void setSmall(Small small) {
        this.small = small;
    }

    @JsonProperty("medium")
    public Medium getMedium() {
        return medium;
    }

    @JsonProperty("medium")
    public void setMedium(Medium medium) {
        this.medium = medium;
    }

    @JsonProperty("large")
    public Large getLarge() {
        return large;
    }

    @JsonProperty("large")
    public void setLarge(Large large) {
        this.large = large;
    }

    @JsonProperty("legend")
    public String getLegend() {
        return legend;
    }

    @JsonProperty("legend")
    public void setLegend(String legend) {
        this.legend = legend;
    }

    @JsonProperty("cover")
    public String getCover() {
        return cover;
    }

    @JsonProperty("cover")
    public void setCover(String cover) {
        this.cover = cover;
    }

    @JsonProperty("id_image")
    public String getIdImage() {
        return idImage;
    }

    @JsonProperty("id_image")
    public void setIdImage(String idImage) {
        this.idImage = idImage;
    }

    @JsonProperty("position")
    public String getPosition() {
        return position;
    }

    @JsonProperty("position")
    public void setPosition(String position) {
        this.position = position;
    }

    @JsonProperty("associatedVariants")
    public List<Object> getAssociatedVariants() {
        return associatedVariants;
    }

    @JsonProperty("associatedVariants")
    public void setAssociatedVariants(List<Object> associatedVariants) {
        this.associatedVariants = associatedVariants;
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