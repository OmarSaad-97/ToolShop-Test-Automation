package com.toolshop.api.models.response.invoice;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Status of a generated document download, such as an invoice PDF.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DownloadResponse {

    private String id;
    private String name;
    private String type;
    private String status;
    private String filename;

    public DownloadResponse(String id, String name, String type, String status, String filename) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.status = status;
        this.filename = filename;
    }

    public DownloadResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getFilename() { return filename; }
    public void setFilename(String filename) { this.filename = filename; }
}
