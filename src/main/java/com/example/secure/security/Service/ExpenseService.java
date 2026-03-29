package com.example.secure.security.Service;

import com.example.secure.security.Entitites.Expense;
import com.example.secure.security.Entitites.InventoryItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<Expense> getAllExpenses() {
        Query query = new Query();
        query.with(Sort.by(Sort.Direction.DESC, "date"));
        return mongoTemplate.find(query, Expense.class);
    }
    public void updateItem(Expense expense) {
        mongoTemplate.save(expense);
    }

    public void deleteItem(String expenseId) {
        Query query = new Query(Criteria.where("id").is(expenseId));
        mongoTemplate.remove(query, Expense.class);
    }

    public List<Expense> getExpensesByDepartment(String department) {
        if (department == null || department.isEmpty()) {
            return getAllExpenses();
        }

        Query query = new Query(Criteria.where("department").is(department))
                .with(Sort.by(Sort.Direction.DESC, "date"));
        return mongoTemplate.find(query, Expense.class);
    }
    public Expense createExpense(Expense expense) {
        if (expense.getEntryDate() == null) {
            expense.setEntryDate(convertToDate(LocalDate.now()));
        }
        return mongoTemplate.save(expense);
    }

    private Date convertToDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    public List<String> getUniqueDepartments() {
        return Arrays.asList(
                "Customer Support",
                "HR",
                "Finance",
                "Marketing",
                "Engineering"
        );
    }
}
