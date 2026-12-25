package com.toolshop.api.models.request.contact;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.toolshop.utilities.enums.ContactStatus;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContactStatusRequest {

    private ContactStatus status;

    public ContactStatusRequest() {
    }

    public ContactStatusRequest(ContactStatus status) {
        this.status = status;
    }

    public ContactStatus getStatus() { return status; }
    public void setStatus(ContactStatus status) { this.status = status; }
}
