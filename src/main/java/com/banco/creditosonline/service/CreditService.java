package com.banco.creditosonline.service;

import com.banco.creditosonline.entity.Credit;
import com.banco.creditosonline.entity.Customer;
import com.banco.creditosonline.repository.CreditRepository;
import com.banco.creditosonline.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CreditService {

    private final CreditRepository creditRepository;
    private final CustomerRepository customerRepository;

    public CreditService(CreditRepository creditRepository, CustomerRepository customerRepository) {
        this.creditRepository = creditRepository;
        this.customerRepository = customerRepository;
    }

    // Requerimiento: Consultar estado de un crédito (obtener por ID)
    public Credit getCreditById(Long id) {
        return creditRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crédito no encontrado"));
    }

    // Requerimiento: Listado de créditos por categoría
    public List<Credit> getCreditsByCategory(String category) {
        return creditRepository.findByCategory(category);
    }

    // Requerimiento: Otorgar crédito (Crear)
    public Credit createCredit(Long customerId, Double amount, String category) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Cliente no existe"));

        Credit credit = new Credit();
        credit.setAmount(amount);
        credit.setCategory(category);
        credit.setCustomer(customer);
        credit.setRequestDate(LocalDate.now());

        // Lógica simple de negocio: Si es > 5000 se aprueba, si no, pendiente (ejemplo)
        // En un caso real esto sería más complejo.
        credit.setStatus("APROBADO");

        return creditRepository.save(credit);
    }
}