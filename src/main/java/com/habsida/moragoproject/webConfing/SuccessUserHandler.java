package com.habsida.moragoproject.webConfing;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.PrintWriter;

@Component
public class SuccessUserHandler implements AuthenticationSuccessHandler {

        @Override
        public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {
            response.setContentType("application/json");
            response.setStatus(HttpServletResponse.SC_OK);

            String redirectUrl;
            String roles = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).findFirst().orElse("");
            if (roles.equals("ROLE_ADMIN")) {
                redirectUrl = "/admin/home";
            } else if (roles.equals("ROLE_USER")) {
                redirectUrl = "/user/home";
            } else {
                redirectUrl = "/login";
            }
            String jsonResponse = String.format("{\"message\": \"Login successful\", \"roles\": \"%s\", \"redirectUrl\": \"%s\"}",
            authentication.getAuthorities().toString(), redirectUrl);
            PrintWriter writer = response.getWriter();
            writer.write(jsonResponse);
            writer.flush();
    }
}
