package com.example.webcrawler.json.data.terradent;

import com.fasterxml.jackson.annotation.*;

import javax.annotation.Generated;
import java.util.LinkedHashMap;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "small_default",
        "cart_default",
        "home_default",
        "medium_default",
        "large_default"
})
@Generated("jsonschema2pojo")
public class BySize {

    @JsonProperty("small_default")
    private SmallDefault smallDefault;
    @JsonProperty("cart_default")
    private CartDefault cartDefault;
    @JsonProperty("home_default")
    private HomeDefault homeDefault;
    @JsonProperty("medium_default")
    private MediumDefault mediumDefault;
    @JsonProperty("large_default")
    private LargeDefault largeDefault;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    @JsonProperty("small_default")
    public SmallDefault getSmallDefault() {
        return smallDefault;
    }

    @JsonProperty("small_default")
    public void setSmallDefault(SmallDefault smallDefault) {
        this.smallDefault = smallDefault;
    }

    @JsonProperty("cart_default")
    public CartDefault getCartDefault() {
        return cartDefault;
    }

    @JsonProperty("cart_default")
    public void setCartDefault(CartDefault cartDefault) {
        this.cartDefault = cartDefault;
    }

    @JsonProperty("home_default")
    public HomeDefault getHomeDefault() {
        return homeDefault;
    }

    @JsonProperty("home_default")
    public void setHomeDefault(HomeDefault homeDefault) {
        this.homeDefault = homeDefault;
    }

    @JsonProperty("medium_default")
    public MediumDefault getMediumDefault() {
        return mediumDefault;
    }

    @JsonProperty("medium_default")
    public void setMediumDefault(MediumDefault mediumDefault) {
        this.mediumDefault = mediumDefault;
    }

    @JsonProperty("large_default")
    public LargeDefault getLargeDefault() {
        return largeDefault;
    }

    @JsonProperty("large_default")
    public void setLargeDefault(LargeDefault largeDefault) {
        this.largeDefault = largeDefault;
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
