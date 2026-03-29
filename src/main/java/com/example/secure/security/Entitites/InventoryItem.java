package com.example.secure.security.Entitites;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@Document(collection = "inventory")
public class InventoryItem {
    @Id
    private String id;
    private String itemName;
    private String description;
    private Double unitPrice;
    private int quantity;
    private String customerName;  // Changed from employeeEmail
    private Date date;
    // Removed department field
}