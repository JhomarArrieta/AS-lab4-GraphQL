package com.banco.creditosonline.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String documentNumber; // Cédula o ID

    // Relación: Un cliente tiene muchos créditos
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<Credit> credits;
}
