package com.example.secure.security.Entitites;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "ledger")
public class LedgerEntry {
    private Date date;
    private String name;
    private String description;
    private double debit;
    private double credit;
    private double balance;
    private int month;
    private int year;
}