package com.example.securityuidemo.controller;

import com.example.securityuidemo.model.Item;
import com.example.securityuidemo.service.ItemService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ItemController {

  private final ItemService service;
  public ItemController(ItemService service) { this.service = service; }

  @GetMapping("/login")
  public String login() { return "login"; }

  @GetMapping({"/", "/items"})
  public String list(Model model, Authentication auth) {
    model.addAttribute("items", service.findAll());
    model.addAttribute("auth", auth);
    return "items";
  }

  @GetMapping("/items/edit/{id}")
  public String editForm(@PathVariable Long id, Model model) {
    Item it = service.findById(id);
    if (it == null) return "redirect:/items";
    model.addAttribute("item", it);
    model.addAttribute("action", "/items/edit/" + id);
    model.addAttribute("title", "Edit item");
    return "item-form";
  }

  @PostMapping("/items/edit/{id}")
  public String editSubmit(@PathVariable Long id, @ModelAttribute Item item) {
    item.setId(id);
    service.save(item);
    return "redirect:/items";
  }

  @GetMapping("/items/add")
  public String addForm(Model model) {
    model.addAttribute("item", new Item());
    model.addAttribute("action", "/items/add");
    model.addAttribute("title", "Add item (ADMIN only)");
    return "item-form";
  }

  @PostMapping("/items/add")
  public String addSubmit(@ModelAttribute Item item) {
    service.save(item);
    return "redirect:/items";
  }
}
