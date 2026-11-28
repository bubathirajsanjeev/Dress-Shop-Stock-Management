package com.dressshop.service;

import com.dressshop.dto.CreateBillRequest;
import com.dressshop.entity.*;
import com.dressshop.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ShopService {
    private final ProductRepository products;
    private final BillRepository bills;
    public ShopService(ProductRepository products, BillRepository bills){this.products=products;this.bills=bills;}
    public List<Product> getProducts(){return products.findByActiveTrueOrderByNameAsc();}
    public List<Bill> getRecentBills(){return bills.findTop20ByOrderByCreatedAtDesc();}
    public long getProductCount(){return products.count();}
    public long getLowStockCount(){return products.findByActiveTrueOrderByNameAsc().stream().filter(p->p.getStockQuantity()<=5).count();}
    public BigDecimal getTodaySales(){return bills.findTop20ByOrderByCreatedAtDesc().stream().filter(b->b.getCreatedAt().toLocalDate().equals(java.time.LocalDate.now()) && "PAID".equals(b.getPaymentStatus())).map(Bill::getGrandTotal).reduce(BigDecimal.ZERO,BigDecimal::add);}

    @Transactional
    public Product saveProduct(Product input){
        String code=input.getProductCode().trim().toUpperCase();
        products.findByProductCodeIgnoreCase(code).ifPresent(existing->{if(input.getId()==null || !existing.getId().equals(input.getId())) throw new ResponseStatusException(HttpStatus.CONFLICT,"Product code already exists");});
        input.setProductCode(code); return products.save(input);
    }

    @Transactional
    public Product setStock(Long id, Integer quantity){
        if(quantity==null || quantity<0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Stock cannot be negative");
        Product product=products.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));
        product.setStockQuantity(quantity); return products.save(product);
    }

    @Transactional
    public Bill createPaidBill(CreateBillRequest request){
        BigDecimal discount=request.getDiscountPercent();
        if(discount==null || discount.compareTo(BigDecimal.ZERO)<0 || discount.compareTo(new BigDecimal("30"))>0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Discount must be between 0 and 30 percent");
        String method=request.getPaymentMethod().trim().toUpperCase();
        if(!List.of("CASH","UPI","CARD").contains(method)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Choose Cash, UPI or Card");
        Bill bill=new Bill();
        bill.setBillNumber("DS-"+LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyMMddHHmmssSSS")));
        bill.setCustomerName(blankToNull(request.getCustomerName())); bill.setCustomerPhone(blankToNull(request.getCustomerPhone()));
        BigDecimal subtotal=BigDecimal.ZERO;
        for(CreateBillRequest.Line line:request.getItems()){
            Product product=products.findActiveByIdForUpdate(line.getProductId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));
            if(line.getQuantity()==null || line.getQuantity()<1) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Quantity must be at least 1");
            if(product.getStockQuantity()<line.getQuantity()) throw new ResponseStatusException(HttpStatus.CONFLICT,"Insufficient stock for "+product.getName()+". Available: "+product.getStockQuantity());
            BigDecimal lineTotal=product.getSellingPrice().multiply(BigDecimal.valueOf(line.getQuantity())).setScale(2,RoundingMode.HALF_UP);
            subtotal=subtotal.add(lineTotal);
            product.setStockQuantity(product.getStockQuantity()-line.getQuantity());
            products.save(product);
            bill.addItem(new BillItem(product,line.getQuantity(),product.getSellingPrice(),lineTotal));
        }
        BigDecimal discountAmount=subtotal.multiply(discount).divide(new BigDecimal("100"),2,RoundingMode.HALF_UP);
        bill.setSubtotal(subtotal.setScale(2,RoundingMode.HALF_UP)); bill.setDiscountPercent(discount);
        bill.setDiscountAmount(discountAmount); bill.setGrandTotal(subtotal.subtract(discountAmount).setScale(2,RoundingMode.HALF_UP));
        bill.setPaymentMethod(method); bill.setPaymentStatus("PAID"); bill.setCreatedAt(LocalDateTime.now());
        return bills.save(bill);
    }
    public Bill getBill(Long id){return bills.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Bill not found"));}
    private String blankToNull(String s){return s==null||s.isBlank()?null:s.trim();}
}
