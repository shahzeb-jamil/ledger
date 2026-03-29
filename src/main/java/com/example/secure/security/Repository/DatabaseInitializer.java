package com.example.secure.security.Repository;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class DatabaseInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;


    @Override
    public void run(String... args) throws Exception {
     this.userRepository.createUser();
     this.roleRepository.create_Roles();
     this.roleRepository.create_User_Roles();
    }
}
