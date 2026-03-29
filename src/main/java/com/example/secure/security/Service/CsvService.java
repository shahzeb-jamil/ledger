package com.example.secure.security.Service;

import com.example.secure.security.Entitites.CsvRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

@Service
public class CsvService {

    @Autowired
    private MongoTemplate mongoTemplate;

    public Map<String, Object> processCsvFile(MultipartFile file) throws IOException {
        Map<String, Integer> nameCountMap = new HashMap<>(); // To track name counts
        List<String> duplicateUsers = new ArrayList<>(); // To store duplicate users
        int totalDuplicateCount = 0; // To store the sum of all duplicates

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String line;

            // Read the first line to get headers
            if ((line = reader.readLine()) != null) {
                String[] headers = line.split(","); // Assuming CSV format
                // Validate headers
                if (!isValidHeaders(headers)) {
                    throw new IllegalArgumentException("Invalid headers: expected 'name' and 'data'.");
                }
            }

            // Read remaining lines for records
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(","); // Assuming CSV format
                String name = values[0]; // Assuming the name is the first column
                String data = values[1]; // Assuming data is the second column

                // Save the record using MongoTemplate
                CsvRecord record = new CsvRecord();
                record.setName(name);
                record.setData(data);
                mongoTemplate.save(record);

                // Count occurrences and track duplicates
                int count = nameCountMap.getOrDefault(name, 0) + 1;
                nameCountMap.put(name, count);

                if (count == 2) {
                    duplicateUsers.add(name); // Add user to duplicate list when found again
                }

                // Increment total duplicate count for any occurrence after the first one
                if (count > 1) {
                    totalDuplicateCount++;
                }
            }
        }

        // Fetch all records from MongoDB (i.e., all users in the database)
        List<CsvRecord> allUsers = mongoTemplate.findAll(CsvRecord.class);

        // Prepare the response map
        Map<String, Object> response = new HashMap<>();
        response.put("duplicateUsersList", duplicateUsers); // List of duplicate users
        response.put("totalDuplicateCount", totalDuplicateCount); // Sum of all duplicates
        response.put("allUsers", allUsers); // List of all users in the database

        return response;
    }

    private boolean isValidHeaders(String[] headers) {
        return headers.length == 2 && "name".equalsIgnoreCase(headers[0]) && "data".equalsIgnoreCase(headers[1]);
    }
}
