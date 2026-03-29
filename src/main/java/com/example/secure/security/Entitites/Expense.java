package com.example.secure.security.Entitites;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Document(collection = "expenses")
public class Expense {
    @Id
    private String id;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date entryDate;
    private String employeeName;
    private String department;
    private String description;
    private Double amount;
}