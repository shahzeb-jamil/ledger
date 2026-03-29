package com.example.secure.security.Controller;

import com.example.secure.security.Entitites.RegisterRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RegistrationController {

    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("registerRequest", new RegisterRequest());
        return "register"; // Resolves to /WEB-INF/views/register.jsp
    }
}

