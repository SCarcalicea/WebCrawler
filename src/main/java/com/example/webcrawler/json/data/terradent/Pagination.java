package com.example.webcrawler.json.data.terradent;

import com.fasterxml.jackson.annotation.*;

import javax.annotation.Generated;
import java.util.LinkedHashMap;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "total_items",
        "items_shown_from",
        "items_shown_to",
        "current_page",
        "pages_count",
        "pages",
        "should_be_displayed"
})
@Generated("jsonschema2pojo")
public class Pagination {

    @JsonProperty("total_items")
    private String totalItems;
    @JsonProperty("items_shown_from")
    private Integer itemsShownFrom;
    @JsonProperty("items_shown_to")
    private String itemsShownTo;
    @JsonProperty("current_page")
    private Integer currentPage;
    @JsonProperty("pages_count")
    private Integer pagesCount;
    @JsonProperty("pages")
    private Pages pages;
    @JsonProperty("should_be_displayed")
    private Boolean shouldBeDisplayed;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    @JsonProperty("total_items")
    public String getTotalItems() {
        return totalItems;
    }

    @JsonProperty("total_items")
    public void setTotalItems(String totalItems) {
        this.totalItems = totalItems;
    }

    @JsonProperty("items_shown_from")
    public Integer getItemsShownFrom() {
        return itemsShownFrom;
    }

    @JsonProperty("items_shown_from")
    public void setItemsShownFrom(Integer itemsShownFrom) {
        this.itemsShownFrom = itemsShownFrom;
    }

    @JsonProperty("items_shown_to")
    public String getItemsShownTo() {
        return itemsShownTo;
    }

    @JsonProperty("items_shown_to")
    public void setItemsShownTo(String itemsShownTo) {
        this.itemsShownTo = itemsShownTo;
    }

    @JsonProperty("current_page")
    public Integer getCurrentPage() {
        return currentPage;
    }

    @JsonProperty("current_page")
    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    @JsonProperty("pages_count")
    public Integer getPagesCount() {
        return pagesCount;
    }

    @JsonProperty("pages_count")
    public void setPagesCount(Integer pagesCount) {
        this.pagesCount = pagesCount;
    }

    @JsonProperty("pages")
    public Pages getPages() {
        return pages;
    }

    @JsonProperty("pages")
    public void setPages(Pages pages) {
        this.pages = pages;
    }

    @JsonProperty("should_be_displayed")
    public Boolean getShouldBeDisplayed() {
        return shouldBeDisplayed;
    }

    @JsonProperty("should_be_displayed")
    public void setShouldBeDisplayed(Boolean shouldBeDisplayed) {
        this.shouldBeDisplayed = shouldBeDisplayed;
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