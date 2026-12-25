package com.toolshop.api.models.response.contact;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.toolshop.api.models.response.UserResponse;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContactResponseFull extends ContactResponseAuthenticated {

    public ContactResponseFull(String name, String email, String subject, String message, String status,
                               String id, String createdAt, String userId, UserResponse user, List<ContactReplyResponse> replies) {
        super(name, email, subject, message, status, id, createdAt, userId);
        this.user = user;
        this.replies = replies;
    }

    public ContactResponseFull(String userId, UserResponse user, List<ContactReplyResponse> replies) {
        super(userId);
        this.user = user;
        this.replies = replies;
    }

    private UserResponse user;
    private List<ContactReplyResponse> replies;

    public UserResponse getUser() { return user; }
    public void setUser(UserResponse user) { this.user = user; }

    public List<ContactReplyResponse> getReplies() { return replies; }
    public void setReplies(List<ContactReplyResponse> replies) { this.replies = replies; }
}
