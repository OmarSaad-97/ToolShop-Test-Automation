package com.toolshop.api.models.response.product;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ImageResponse {

    @JsonProperty("by_name")
    private String byName;

    @JsonProperty("by_url")
    private String byUrl;

    @JsonProperty("source_name")
    private String sourceName;

    @JsonProperty("source_url")
    private String sourceUrl;

    @JsonProperty("file_name")
    private String fileName;

    private String title;
    private String id;

    public ImageResponse(String byName, String byUrl, String sourceName, String sourceUrl, String fileName, String title, String id) {
        this.byName = byName;
        this.byUrl = byUrl;
        this.sourceName = sourceName;
        this.sourceUrl = sourceUrl;
        this.fileName = fileName;
        this.title = title;
        this.id = id;
    }

    public ImageResponse() {
    }

    public String getByName() { return byName; }
    public void setByName(String byName) { this.byName = byName; }

    public String getByUrl() { return byUrl; }
    public void setByUrl(String byUrl) { this.byUrl = byUrl; }

    public String getSourceName() { return sourceName; }
    public void setSourceName(String sourceName) { this.sourceName = sourceName; }

    public String getSourceUrl() { return sourceUrl; }
    public void setSourceUrl(String sourceUrl) { this.sourceUrl = sourceUrl; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
