package com.dressshop.controller;
import com.dressshop.service.ShopService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class PageController {
    private final ShopService service;
    public PageController(ShopService service){this.service=service;}
    @GetMapping("/") public String home(Model model){model.addAttribute("products",service.getProducts());model.addAttribute("bills",service.getRecentBills());model.addAttribute("productCount",service.getProductCount());model.addAttribute("lowStockCount",service.getLowStockCount());model.addAttribute("todaySales",service.getTodaySales());return "index";}
    @GetMapping("/products") public String products(Model model){model.addAttribute("products",service.getProducts());return "products";}
}
