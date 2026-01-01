package com.example.BRFT.POJOS;

public class RequestBodyBRFT {

    private String username;
    private String password;

    public RequestBodyBRFT(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public RequestBodyBRFT() {
    }

    @Override
    public String toString() {
        return "RequestBodyBRFT{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
