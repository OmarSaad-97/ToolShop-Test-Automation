package com.toolshop.api.models.response.contact;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContactResponseAuthenticated extends ContactResponse
{
    @JsonProperty("user_id")
    private String userId;

    public ContactResponseAuthenticated(String name, String email, String subject, String message, String status, String id, String createdAt, String userId) {
        super(name, email, subject, message, status, id, createdAt);
        this.userId = userId;
    }



    public ContactResponseAuthenticated(String userId) {
        this.userId = userId;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}
