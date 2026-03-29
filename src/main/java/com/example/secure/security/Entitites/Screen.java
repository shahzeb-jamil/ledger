package com.example.secure.security.Entitites;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "screens") // MongoDB collection name
public class Screen {
    @Id
    private String screenId;
    private String screenName;
    private Boolean isActive;
    private Integer userId;
}
