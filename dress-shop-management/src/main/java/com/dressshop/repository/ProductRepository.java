package com.dressshop.repository;
import com.dressshop.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
public interface ProductRepository extends JpaRepository<Product,Long> {
    Optional<Product> findByProductCodeIgnoreCase(String code);
    boolean existsByProductCodeIgnoreCase(String code);
    List<Product> findByActiveTrueOrderByNameAsc();
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Product p where p.id = :id and p.active = true")
    Optional<Product> findActiveByIdForUpdate(@Param("id") Long id);
}
