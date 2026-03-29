package com.example.secure.security.Entitites;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "workers")
public class Worker {
    @Id
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String department;
    private int age;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date hireDate;
    private String performance;
    private String address;
    private String phoneNumber;
    private double salary;

}