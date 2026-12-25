package com.toolshop.api.models.request.user;

public class ChangePasswordRequest {
    private String current_password;
    private String new_password;
    private String new_password_confirmation;

    private ChangePasswordRequest(String current_password, String new_password, String new_password_confirmation) {
        this.current_password = current_password;
        this.new_password = new_password;
        this.new_password_confirmation = new_password_confirmation;
    }

    public ChangePasswordRequest() {
    }

    public String getCurrent_password() {
        return current_password;
    }

    public void setCurrent_password(String current_password) {
        this.current_password = current_password;
    }

    public String getNew_password() {
        return new_password;
    }

    public void setNew_password(String new_password) {
        this.new_password = new_password;
    }

    public String getNew_password_confirmation() {
        return new_password_confirmation;
    }

    public void setNew_password_confirmation(String new_password_confirmation) {
        this.new_password_confirmation = new_password_confirmation;
    }

    @Override
    public String toString() {
        return "NewPasswordRequest{" +
                "current_password='" + current_password + '\'' +
                ", new_password='" + new_password + '\'' +
                ", new_password_confirmation='" + new_password_confirmation + '\'' +
                '}';
    }

    public static class Builder {
        private String current_password;
        private String new_password;
        private String new_password_confirmation;

        public Builder setCurrent_password(String current_password) {
            this.current_password = current_password;
            return this;
        }

        public Builder setNew_password(String new_password) {
            this.new_password = new_password;
            return this;
        }

        public Builder setNew_password_confirmation(String new_password_confirmation) {
            this.new_password_confirmation = new_password_confirmation;
            return this;
        }

        public ChangePasswordRequest build() {
            return new ChangePasswordRequest(current_password, new_password, new_password_confirmation);
        }


    }
}
