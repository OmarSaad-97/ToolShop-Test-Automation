package com.toolshop.api.models.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CategoryRequest {

    private String name;
    private String slug;

    // Not annotated with NON_NULL, so a null parent_id is sent as "parent_id": null
    @JsonProperty("parent_id")
    private String parentId;

    public CategoryRequest() {
    }

    public CategoryRequest(String name, String slug, String parentId) {
        this.name = name;
        this.slug = slug;
        this.parentId = parentId;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }

    public String getParentId() { return parentId; }
    public void setParentId(String parentId) { this.parentId = parentId; }

}
