package com.example.secure.security.Service;

import com.example.secure.security.Entitites.InventoryItem;
import com.example.secure.security.Entitites.Worker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {
    @Autowired
    private MongoTemplate mongoTemplate;

    public void createItem(InventoryItem item) {
        item.setDate(new Date());

        mongoTemplate.save(item);
    }

    public void updateItem(InventoryItem item) {
        item.setDate(new Date());

        mongoTemplate.save(item);
    }

    public void deleteItem(String itemId) {
        Query query = new Query(Criteria.where("id").is(itemId));
        mongoTemplate.remove(query, InventoryItem.class);
    }

    public List<InventoryItem> getAllItems(String sortBy, String sortOrder) {
        Sort.Direction direction = sortOrder.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Query query = new Query().with(Sort.by(direction, sortBy));
        return mongoTemplate.find(query, InventoryItem.class);
    }
    public List<InventoryItem> searchItemsByName(String itemName) {
        // Use a case-insensitive regex pattern for partial matching
        String regexPattern = ".*" + itemName + ".*";
        Query query = new Query();
        query.addCriteria(Criteria.where("itemName").regex(regexPattern, "i"));
        return mongoTemplate.find(query, InventoryItem.class);
    }

    public List<InventoryItem> getItemsByDepartment(String department) {
        Query query = new Query(Criteria.where("department").is(department)).with(Sort.by(Sort.Direction.DESC, "date"));
        return mongoTemplate.find(query, InventoryItem.class);
    }
}