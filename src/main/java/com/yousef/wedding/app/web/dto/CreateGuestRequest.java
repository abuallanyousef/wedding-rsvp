package com.yousef.wedding.app.web.dto;

public class CreateGuestRequest {

    private String token;
    private String fullName;

    public CreateGuestRequest() {}

    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }

    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}
