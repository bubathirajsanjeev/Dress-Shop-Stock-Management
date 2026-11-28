package com.dressshop.controller;
import com.dressshop.dto.CreateBillRequest;
import com.dressshop.entity.Bill;
import com.dressshop.entity.Product;
import com.dressshop.service.ShopService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api")
public class ApiController {
    private final ShopService service;
    public ApiController(ShopService service){this.service=service;}
    @GetMapping("/products") public List<Product> products(){return service.getProducts();}
    @PostMapping("/products") public Product addProduct(@Valid @RequestBody Product product){return service.saveProduct(product);}
    @PutMapping("/products/{id}/stock") public Product setStock(@PathVariable Long id,@RequestParam Integer quantity){return service.setStock(id,quantity);}
    @PostMapping("/bills") public ResponseEntity<Map<String,Object>> createBill(@Valid @RequestBody CreateBillRequest request){Bill bill=service.createPaidBill(request);return ResponseEntity.ok(Map.of("billId",bill.getId(),"billNumber",bill.getBillNumber(),"redirectUrl","/receipt/"+bill.getId(),"message","Payment recorded and stock updated"));}
    @GetMapping("/bills/{id}") public Bill bill(@PathVariable Long id){return service.getBill(id);}
}
