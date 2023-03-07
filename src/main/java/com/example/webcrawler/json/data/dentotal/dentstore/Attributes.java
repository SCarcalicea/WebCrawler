package com.example.webcrawler.json.data.dentotal.dentstore;

import com.fasterxml.jackson.annotation.*;

import javax.annotation.Generated;
import java.util.LinkedHashMap;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "3157"
})
@Generated("jsonschema2pojo")
public class Attributes {

    @JsonProperty("3157")
    private _3157 _3157;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    @JsonProperty("3157")
    public _3157 get3157() {
        return _3157;
    }

    @JsonProperty("3157")
    public void set3157(_3157 _3157) {
        this._3157 = _3157;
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
