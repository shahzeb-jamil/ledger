package com.example.secure.security.Controller;

import com.example.secure.security.Entitites.Expense;
import com.example.secure.security.Entitites.InventoryItem;
import com.example.secure.security.Entitites.LedgerEntry;
import com.example.secure.security.Service.ExpenseService;
import com.example.secure.security.Service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Controller
@RequestMapping("/ledger")
public class LedgerController {

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private ExpenseService expenseService;

    @GetMapping("/report")
    public String showLedgerReport(
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Integer year,
            Model model) {

        // Get all inventory items
        List<InventoryItem> inventoryItems = inventoryService.getAllItems("date", "desc");

        // Get all expenses
        List<Expense> expenses = expenseService.getAllExpenses();

        // Convert inventory items to ledger entries
        List<LedgerEntry> inventoryEntries = inventoryItems.stream()
                .map(item -> {
                    LedgerEntry entry = new LedgerEntry();
                    entry.setDate(item.getDate());
                    entry.setName(item.getCustomerName());
                    entry.setDescription(item.getItemName() + (item.getDescription() != null ? " - " + item.getDescription() : ""));

                    // Check if it's credit or debit based on description
                    boolean isCredit = item.getDescription() != null &&
                            item.getDescription().toLowerCase().contains("credit");

                    double amount = item.getUnitPrice() * item.getQuantity();
                    if (isCredit) {
                        entry.setCredit(amount);
                    } else {
                        entry.setDebit(amount);
                    }

                    // Set month and year for filtering
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(item.getDate());
                    entry.setMonth(cal.get(Calendar.MONTH));
                    entry.setYear(cal.get(Calendar.YEAR));

                    return entry;
                })
                .collect(Collectors.toList());

        // Convert expenses to ledger entries
        List<LedgerEntry> expenseEntries = expenses.stream()
                .map(expense -> {
                    LedgerEntry entry = new LedgerEntry();
                    entry.setDate(expense.getEntryDate());
                    entry.setName(expense.getEmployeeName());
                    entry.setDescription(expense.getDescription() + " (" + expense.getDepartment() + ")");
                    entry.setDebit(expense.getAmount());

                    // Set month and year for filtering
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(expense.getEntryDate());
                    entry.setMonth(cal.get(Calendar.MONTH));
                    entry.setYear(cal.get(Calendar.YEAR));

                    return entry;
                })
                .collect(Collectors.toList());

        // Combine both lists
        List<LedgerEntry> allEntries = Stream.concat(
                        inventoryEntries.stream(),
                        expenseEntries.stream())
                .sorted(Comparator.comparing(LedgerEntry::getDate).reversed())
                .collect(Collectors.toList());

        // Calculate running balance
        double runningBalance = 0;
        for (int i = allEntries.size() - 1; i >= 0; i--) {
            LedgerEntry entry = allEntries.get(i);
            runningBalance += entry.getCredit() - entry.getDebit();
            entry.setBalance(runningBalance);
        }

        // Filter by month and year if provided
        if (month != null || year != null) {
            allEntries = allEntries.stream()
                    .filter(entry -> {
                        boolean match = true;
                        if (month != null) {
                            match = match && entry.getMonth() == month;
                        }
                        if (year != null) {
                            match = match && entry.getYear() == year;
                        }
                        return match;
                    })
                    .collect(Collectors.toList());
        }

        model.addAttribute("ledgerEntries", allEntries);
        return "ledger";
    }
}