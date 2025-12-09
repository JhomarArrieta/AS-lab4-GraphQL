package com.banco.creditosonline.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "credit")
public class Credit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;
    private String status;   // Ej: Aprobado, Rechazado, Pendiente
    private String category; // Ej: Vivienda, Vehículo, Personal
    private LocalDate requestDate;

    // Relación: Un crédito pertenece a un cliente
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
}