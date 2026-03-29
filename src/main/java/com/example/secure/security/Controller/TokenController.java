package com.example.secure.security.Controller;

import com.example.secure.security.Entitites.TokenRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
public class TokenController {

        @GetMapping("/token")
        public String showTokenPage(Model model) {
            model.addAttribute("tokenRequest", new TokenRequest());
            return "token"; // Resolves to login.jsp
        }
    @PostMapping("/validate-token")
    public ResponseEntity<Map<String, String>> validateToken(HttpServletRequest request) {
        try {
            String authHeader = request.getHeader("Authorization");

            // Debug logging
            System.out.println("Received auth header: " + authHeader);

            if (authHeader == null || !authHeader.startsWith("Bearer")) {
                Map<String, String> response = new HashMap<>();
                response.put("message", "Invalid token format. Authorization header must start with 'Bearer '");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(response);
            }

            String token = authHeader.substring(6);
            // Debug logging
            System.out.println("Extracted token: " + token);

            // If we reach here, token is valid
            Map<String, String> response = new HashMap<>();
            response.put("message", "Token is valid");
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            // Debug logging
            System.out.println("Error validating token: " + e.getMessage());

            Map<String, String> response = new HashMap<>();
            response.put("message", "Token validation failed: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(response);
        }
    }

    }
