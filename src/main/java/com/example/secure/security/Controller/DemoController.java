package com.example.secure.security.Controller;

import com.example.secure.security.Entitites.User;
import com.example.secure.security.Service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/demo")
@RequiredArgsConstructor
public class DemoController {
    private final AuthenticationService service;



    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all")
    public List<User> getAll(){
        return this.service.getAll();
    }
}
