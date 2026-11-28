package com.dressshop.controller;
import com.dressshop.service.ShopService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
@Controller
public class ReceiptController {
    private final ShopService service;
    public ReceiptController(ShopService service){this.service=service;}
    @GetMapping("/receipt/{id}") public String receipt(@PathVariable Long id,Model model){model.addAttribute("bill",service.getBill(id));return "receipt";}
}
