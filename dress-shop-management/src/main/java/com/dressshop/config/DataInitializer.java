package com.dressshop.config;
import com.dressshop.entity.Product;
import com.dressshop.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
@Configuration
public class DataInitializer {
    @Bean CommandLineRunner seedProducts(ProductRepository repository){return args->{
        if(repository.count()==0){
            repository.save(new Product("ST123","Men's Shirt","Men's Wear","L","Blue",new BigDecimal("500.00"),25));
            repository.save(new Product("JP101","Jeans Pant","Men's Wear","32","Black",new BigDecimal("1000.00"),15));
            repository.save(new Product("TS201","T-Shirt","Men's Wear","M","White",new BigDecimal("300.00"),30));
            repository.save(new Product("SR301","Saree","Women's Wear","Free Size","Red",new BigDecimal("1500.00"),12));
            repository.save(new Product("CD401","Chudidar","Women's Wear","M","Green",new BigDecimal("900.00"),18));
        }
    };}
}
