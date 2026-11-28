package com.dressshop.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;
public class CreateBillRequest {
    private String customerName;
    private String customerPhone;
    @NotNull @DecimalMin("0.0") @DecimalMax("30.0") private BigDecimal discountPercent;
    @NotBlank private String paymentMethod;
    @NotEmpty @Valid private List<Line> items;
    public static class Line {
        @NotNull @Positive private Long productId;
        @NotNull @Min(1) @Max(10000) private Integer quantity;
        public Long getProductId(){return productId;} public void setProductId(Long v){productId=v;}
        public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
    }
    public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
    public String getCustomerPhone(){return customerPhone;} public void setCustomerPhone(String v){customerPhone=v;}
    public BigDecimal getDiscountPercent(){return discountPercent;} public void setDiscountPercent(BigDecimal v){discountPercent=v;}
    public String getPaymentMethod(){return paymentMethod;} public void setPaymentMethod(String v){paymentMethod=v;}
    public List<Line> getItems(){return items;} public void setItems(List<Line> v){items=v;}
}
