package com.toolshop.api.models.response;

import com.toolshop.api.models.request.user.Address;

public class UserResponse {

    private String first_name;
    private String last_name;
    private Address address;
    private String phone;
    private String dob;
    private String email;
    private String id;
    private String provider;
    private boolean totp_enabled;
    private boolean enabled;
    private int failed_login_attempts;
    private String created_at;

    public UserResponse() {
    }

    // Getters and Setters

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public boolean isTotp_enabled() {
        return totp_enabled;
    }

    public void setTotp_enabled(boolean totp_enabled) {
        this.totp_enabled = totp_enabled;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public int getFailed_login_attempts() {
        return failed_login_attempts;
    }

    public void setFailed_login_attempts(int failed_login_attempts) {
        this.failed_login_attempts = failed_login_attempts;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }
}