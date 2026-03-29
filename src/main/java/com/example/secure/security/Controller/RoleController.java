package com.example.secure.security.Controller;

import com.example.secure.security.Entitites.Role;
import com.example.secure.security.Entitites.RoleAssignmentRequest;
import com.example.secure.security.Entitites.User;
import com.example.secure.security.Repository.RoleRepository;
import com.example.secure.security.Repository.UserRepository;
import com.example.secure.security.exception.CustomException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/roles")
public class RoleController {

    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private UserRepository userRepository;

    // API to assign role to user
    @PostMapping("/assign")
    public ResponseEntity<String> assignRoleToUser(@RequestBody RoleAssignmentRequest request) {
        int roleId = this.roleRepository.getRoleIdByName(request.getRoleName());
        this.roleRepository.assignRoleToUser(request.getUserId(), roleId);
        return ResponseEntity.ok("Role assigned successfully");
    }


}
