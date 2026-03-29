package com.example.secure.security.Repository;

import com.example.secure.security.Entitites.Role;
import com.example.secure.security.Entitites.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Repository
public class UserRepository {

    @Autowired
    private RoleRepository repository;

//    @Qualifier("primaryJdbcTemplate")
    @Autowired
    private JdbcTemplate jdbcTemplate;


    public void createUser(){

        String query="""
                 CREATE TABLE IF NOT EXISTS users (
                id INT AUTO_INCREMENT PRIMARY KEY,
                firstname VARCHAR(50) NOT NULL,
                lastname VARCHAR(50) NOT NULL,
                email VARCHAR(100) NOT NULL UNIQUE,
                password VARCHAR(100) NOT NULL
        );
        """;
    jdbcTemplate.update(query);
}

public List<User> findAll() {
    String sql = "SELECT * FROM users";
    return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
}

    public Optional<User> findByEmail(String email) {
        String userSql = "SELECT * FROM users WHERE email = ?";
        List<User> users = jdbcTemplate.query(userSql, new Object[]{email}, new BeanPropertyRowMapper<>(User.class));

        if (users.isEmpty()) {
            return Optional.empty();
        }

        // Get the user object
        User user = users.get(0);

        // Fetch roles for the user

        List<Role> roles = repository.fetchRolesDB(user.getId());
        if (!roles.isEmpty()) {
            user.setRole(roles.get(0)); // Assuming a single role system, set the first role
        }

        return Optional.of(user);
    }


public int save(User user) {
    String sql = "INSERT INTO users (firstname, lastname, email, password) VALUES (?, ?, ?, ?)";
    return jdbcTemplate.update(sql, user.getFirstname(), user.getLastname(), user.getEmail(), user.getPassword());
}
//    public PageImpl<User> findAllWithPagination(Pageable pageable) {
//        int pageSize = pageable.getPageSize();
//        int offset = pageable.getPageNumber() * pageSize;
//
//        // Fetch the users based on pagination parameters
//        String sql = "SELECT * FROM users LIMIT ? OFFSET ?";
//        List<User> users = jdbcTemplate.query(
//                sql,
//                new BeanPropertyRowMapper<>(User.class),
//                pageSize,
//                offset
//        );
//
//        // Fetch the total count of users
//        String countSql = "SELECT COUNT(*) FROM users";
//        Integer total = jdbcTemplate.queryForObject(countSql, Integer.class);
//
//        // Return a PageImpl object
//        return new PageImpl<>(users, pageable, total);
//    }
}
