package com.nyxoria.shared.infrastructure.web;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.web.csrf.CsrfToken;

@RestController
public class SessionController {
    @GetMapping("/session")
    public SessionResponse session(@AuthenticationPrincipal OidcUser user){
        return new SessionResponse(
                user.getSubject(),
                user.getPreferredUsername()
        );
    }

    public record SessionResponse(String subject, String username){}

    @GetMapping("/csrf")
    public CsrfResponse csrf(CsrfToken csrfToken){
        return new CsrfResponse(
                csrfToken.getHeaderName(),
                csrfToken.getToken()
        );
    }

    public record CsrfResponse(String headerName, String token){}
}

