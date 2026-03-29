package com.example.secure.security.Controller;

import com.example.secure.security.Entitites.PaginationRequest;
import com.example.secure.security.Entitites.User;
import com.example.secure.security.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.domain.PageImpl;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {





    //  private final UserRepository userRepository;

//    @PostMapping("/paginated")
//    public ResponseEntity<PageImpl<User>> getUsersPaginated(@RequestBody PaginationRequest request) {
//        int page = request.getPage();
//        int size = request.getSize();
//
//        Pageable pageable = PageRequest.of(page, size);
//
//        // Fetch paginated results from the repository
//        PageImpl<User> usersPage = userRepository.findAllWithPagination(pageable);

    //
    //   }
}
