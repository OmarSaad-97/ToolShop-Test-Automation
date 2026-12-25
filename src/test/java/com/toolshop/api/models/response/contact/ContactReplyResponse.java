package com.toolshop.api.models.response.contact;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.toolshop.api.models.response.UserResponse;

public class ContactReplyResponse {
    private String message;

    private String id;

    @JsonProperty("created_at")
    private String createdAt;

    private UserResponse user;

    public ContactReplyResponse(String message, String id, String createdAt, UserResponse user) {
        this.message = message;
        this.id = id;
        this.createdAt = createdAt;
        this.user = user;
    }

    public ContactReplyResponse() {
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public UserResponse getUser() {
        return user;
    }

    public void setUser(UserResponse user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "ContactReplyResponse{" +
                "message='" + message + '\'' +
                ", id='" + id + '\'' +
                ", createdAt='" + createdAt + '\'' +
                ", user=" + user +
                '}';
    }
}
