package com.banco.creditosonline.repository;

import com.banco.creditosonline.entity.Credit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CreditRepository extends JpaRepository<Credit, Long> {
    // Necesitamos buscar créditos por categoría según el requerimiento
    List<Credit> findByCategory(String category);
}