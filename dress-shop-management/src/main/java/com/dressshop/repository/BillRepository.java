package com.dressshop.repository;
import com.dressshop.entity.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BillRepository extends JpaRepository<Bill,Long> { List<Bill> findTop20ByOrderByCreatedAtDesc(); }
