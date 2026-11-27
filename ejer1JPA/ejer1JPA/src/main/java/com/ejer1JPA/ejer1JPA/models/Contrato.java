package com.ejer1JPA.ejer1JPA.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contrato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @Column(unique = true)
    @NotBlank(message = "Codigo de contrato obligatorio")
    private String codigoContrato;

    @Column(unique = true)
    @NotBlank(message = "Email obligatorio")
    @Email
    private String emailResponsable;

    @Column(nullable = false)
    private LocalDate fechaFirma;

    @Column()
    private BigDecimal costeTotal;

    @Column(unique = true)
    private Integer kmMax;

    @Column()
    private String descripcion;

    @Column()
    private CATEGORIA categoria;

    @Column()
    private Boolean aceptado;



}
