package com.example.secure.security.Controller;

import com.example.secure.security.Entitites.AuthenticationRequest;
import com.example.secure.security.Entitites.RegisterRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("authenticationRequest", new AuthenticationRequest());
        return "login"; // Resolves to login.jsp
    }

}
