package com.dressshop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="bills")
public class Bill {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true, length=40) private String billNumber;
    private String customerName;
    private String customerPhone;
    @Column(nullable=false, precision=10, scale=2) private BigDecimal subtotal;
    @Column(nullable=false, precision=10, scale=2) private BigDecimal discountPercent;
    @Column(nullable=false, precision=10, scale=2) private BigDecimal discountAmount;
    @Column(nullable=false, precision=10, scale=2) private BigDecimal grandTotal;
    @Column(nullable=false, length=20) private String paymentMethod;
    @Column(nullable=false, length=20) private String paymentStatus;
    @Column(nullable=false) private LocalDateTime createdAt;
    @OneToMany(mappedBy="bill", cascade=CascadeType.ALL, orphanRemoval=true, fetch=FetchType.LAZY)
    private List<BillItem> items = new ArrayList<>();
    public Bill(){}
    public void addItem(BillItem item){items.add(item); item.setBill(this);}
    public Long getId(){return id;} public String getBillNumber(){return billNumber;} public void setBillNumber(String v){billNumber=v;}
    public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
    public String getCustomerPhone(){return customerPhone;} public void setCustomerPhone(String v){customerPhone=v;}
    public BigDecimal getSubtotal(){return subtotal;} public void setSubtotal(BigDecimal v){subtotal=v;}
    public BigDecimal getDiscountPercent(){return discountPercent;} public void setDiscountPercent(BigDecimal v){discountPercent=v;}
    public BigDecimal getDiscountAmount(){return discountAmount;} public void setDiscountAmount(BigDecimal v){discountAmount=v;}
    public BigDecimal getGrandTotal(){return grandTotal;} public void setGrandTotal(BigDecimal v){grandTotal=v;}
    public String getPaymentMethod(){return paymentMethod;} public void setPaymentMethod(String v){paymentMethod=v;}
    public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String v){paymentStatus=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
    public List<BillItem> getItems(){return items;}
}
