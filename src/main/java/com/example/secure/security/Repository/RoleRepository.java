package com.example.secure.security.Repository;

import com.example.secure.security.Entitites.Role;
import com.example.secure.security.Entitites.User;
import com.example.secure.security.exception.CustomException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RoleRepository {

    @Autowired
//    @Qualifier("primaryJdbcTemplate")
    private JdbcTemplate jdbcTemplate;



    public void create_Roles(){

        String query="""
                 CREATE TABLE IF NOT EXISTS role (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                      name VARCHAR(20) NOT NULL UNIQUE
                  );
        """;
        jdbcTemplate.update(query);
    }
    public void create_User_Roles(){

        String query="""
                 CREATE TABLE IF NOT EXISTS user_roles (
                                user_id INT,
                                role_id INT,
                                PRIMARY KEY (user_id, role_id),
                                FOREIGN KEY (user_id) REFERENCES users(id),
                                FOREIGN KEY (role_id) REFERENCES role(id)
                            );
                            
        """;
        jdbcTemplate.update(query);
    }

    public int getRoleIdByName(String roleName) {
        String sql = "SELECT id FROM role WHERE name = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{roleName}, Integer.class);
    }


    public List<Role> fetchRolesDB(int id){
        String sql = """
            SELECT r.name 
            FROM user_roles ur
            JOIN role r ON ur.role_id = r.id
            WHERE ur.user_id = ?
            """;
        return jdbcTemplate.query(sql, new Object[]{id}, (rs, rowNum) -> {
            String roleName=rs.getString("name");
            return Role.valueOf(roleName);
        });
    }
    public void assignRoleToUser(Integer userId, Integer roleId) {
        // Assign the role in the database
        String sql = "INSERT INTO user_roles (user_id, role_id) VALUES (?, ?)";
        jdbcTemplate.update(sql, userId, roleId);
        }
    }


