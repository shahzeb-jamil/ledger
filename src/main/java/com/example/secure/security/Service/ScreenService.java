package com.example.secure.security.Service;

import com.example.secure.security.Entitites.Screen;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScreenService {
    @Autowired
    private MongoTemplate mongoTemplate;

    public Screen setScreenAccess(Screen screen) {
        return mongoTemplate.save(screen);
    }
    public List<Screen> getActiveScreensForUser(Integer userId) {
        Query query = new Query();
        query.addCriteria(Criteria.where("userId").is(userId));
        query.addCriteria(Criteria.where("isActive").is(true)); // Fetch active screens only
        return mongoTemplate.find(query, Screen.class);
    }
}
