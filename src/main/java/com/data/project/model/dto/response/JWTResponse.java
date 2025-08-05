package com.data.project.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

@Data
@NoArgsConstructor
public class JWTResponse {
    private String email;
    private Collection<? extends GrantedAuthority> authorities;
    private String accessToken;
    private String refreshToken;
    private String tokenType = "Bearer";

    public JWTResponse(String email,
                       Collection<? extends GrantedAuthority> authorities,
                       String accessToken,
                       String refreshToken) {
        this.email = email;
        this.authorities = authorities;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }
}