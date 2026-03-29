package com.example.secure.security.Controller;

import com.example.secure.security.Entitites.InventoryItem;
import com.example.secure.security.Service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping
    public String showInventory(Model model) {
        model.addAttribute("items", inventoryService.getAllItems("date", "desc"));
        return "inventory";
    }

    @GetMapping("/search")
    public String searchInventory(@RequestParam(required = false) String itemName, Model model) {
        if (itemName != null && !itemName.isEmpty()) {
            model.addAttribute("items", inventoryService.searchItemsByName(itemName));
        } else {
            model.addAttribute("items", inventoryService.getAllItems("date", "desc"));
        }
        model.addAttribute("searchTerm", itemName);
        return "inventory";
    }

    @PostMapping("/new")
    public String createItem(@ModelAttribute InventoryItem item) {
        inventoryService.createItem(item);
        return "redirect:/inventory";
    }

    @PostMapping("/update")
    public String updateItem(@ModelAttribute InventoryItem item) {
        inventoryService.updateItem(item);
        return "redirect:/inventory";
    }

    @PostMapping("/delete")
    public String deleteItem(@RequestParam String itemId) {
        inventoryService.deleteItem(itemId);
        return "redirect:/inventory";
    }
}