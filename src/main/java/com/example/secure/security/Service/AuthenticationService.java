package com.example.secure.security.Service;
import com.example.secure.security.Entitites.*;
import com.example.secure.security.Repository.ProductRepository;
import com.example.secure.security.Repository.UserRepository;
import com.example.secure.security.exception.CustomException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
private final UserRepository repository;
private final PasswordEncoder passwordEncoder;
private final JwtService jwtService;
private final AuthenticationManager authenticationManager;
private final EmailService emailService;
@Autowired
private ScreenService screenService;
private final ProductRepository productRepository;

    public String register(RegisterRequest request) {
        try {
            var user = User.builder()
                    .firstname(request.getFirstname())
                    .lastname(request.getLastname())
                    .email(request.getEmail())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .build();
            repository.save(user);
//            productRepository.updateProductAfterRegistration();
            emailService.sendRegistrationEmail(user.getEmail(), "Welcome to Simpaisa", "Dear " + user.getFirstname() + ",\n\n Thank you for Registration");
            return "Your Registration has been successful";
        } catch (Exception e) {
            e.printStackTrace();
            throw new CustomException("Registration failed: " + e.getMessage());
        }
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
        } catch (BadCredentialsException e) {
            throw new CustomException("Invalid email or password");
        }
        var user = repository.findByEmail(request.getEmail()).orElseThrow();
        var jwtToken = jwtService.generateToken(user);
        List<Screen> activeScreens = screenService.getActiveScreensForUser(user.getId());
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .activeScreens(activeScreens)
                .build();
    }

    public List<User> getAll(){
       return repository.findAll();
    }
}
