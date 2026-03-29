package com.example.secure.security.Controller;


import com.example.secure.security.Entitites.Expense;
import com.example.secure.security.Entitites.InventoryItem;
import com.example.secure.security.Entitites.Worker;
import com.example.secure.security.Service.ExpenseService;
import com.example.secure.security.Service.WorkerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/expenses")
public class ExpenseController {
    @Autowired
    private WorkerService workerService;
    @Autowired
    private ExpenseService expenseService;

    @GetMapping
    public String showExpenses(Model model) {
        model.addAttribute("expenses", expenseService.getAllExpenses());
        model.addAttribute("departments", expenseService.getUniqueDepartments());
        model.addAttribute("workers", workerService.getAllWorkers());
        return "expenses";
    }

    @GetMapping("/filter")
    public String filterExpenses(@RequestParam(required = false) String department, Model model) {
        model.addAttribute("expenses", expenseService.getExpensesByDepartment(department));
        model.addAttribute("departments", expenseService.getUniqueDepartments());
        model.addAttribute("selectedDepartment", department);
        model.addAttribute("workers", workerService.getAllWorkers());
        return "expenses";
    }

    @PostMapping("/new")
    public String createExpense(@ModelAttribute Expense expense) {
        expenseService.createExpense(expense);
        return "redirect:/expenses";
    }
    @GetMapping("/workers")
    @ResponseBody
    public List<Worker> getWorkersByDepartment(@RequestParam(required = false) String department) {
        return workerService.getWorkersByDepartment(department);
    }
    @PostMapping("/update")
    public String updateItem(@ModelAttribute Expense expense) {
        expenseService.updateItem(expense);
        return "redirect:/expenses";
    }

    @PostMapping("/delete")
    public String deleteItem(@RequestParam String expenseId) {
        expenseService.deleteItem(expenseId);
        return "redirect:/expenses";
    }
}