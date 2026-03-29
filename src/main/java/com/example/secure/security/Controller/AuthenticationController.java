package com.example.secure.security.Controller;

import com.example.secure.security.Entitites.AuthenticationRequest;
import com.example.secure.security.Entitites.AuthenticationResponse;
import com.example.secure.security.Service.AuthenticationService;
import com.example.secure.security.Entitites.RegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationService service;
@PostMapping("/register")
    public String register(@ModelAttribute("registerRequest") RegisterRequest request){
return service.register(request);
}
    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authentication(@ModelAttribute("authenticationRequest")
                                                                     AuthenticationRequest request){
return ResponseEntity.ok(service.authenticate(request));
    }
}
