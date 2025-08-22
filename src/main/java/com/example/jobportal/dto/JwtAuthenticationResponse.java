package com.example.jobportal.dto;

import java.util.List;

public class JwtAuthenticationResponse {
    //private String jwt;
    private String accessToken;
    private String tokenType = "Bearer";
    private List<String> roles;  // new field

    public JwtAuthenticationResponse(String jwt, List<String> roles) {
        //this.jwt = jwt;
        this.accessToken = accessToken;
        this.roles = roles;
    }

    public String getJwt() {
        return accessToken;
    }

    public void setJwt(String jwt) {
        this.accessToken = jwt;
    }
}
