package com.banco.creditosonline.repository;

import com.banco.creditosonline.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // Aquí podrías agregar métodos personalizados si los necesitas, ej: findByDocumentNumber
}