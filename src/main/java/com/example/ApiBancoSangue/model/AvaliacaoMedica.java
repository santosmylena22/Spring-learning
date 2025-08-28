package com.example.ApiBancoSangue.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
@Table(name = "Avalicao-medica")
@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class AvaliacaoMedica {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double peso;
    private Double altura;
    private Double temperatura;
    private Double pressaoSistolica;
    private Double pressaoDiastolica;
    private Boolean apto;
    private LocalDate dataAvaliacao;

    @ManyToOne
    private Doador doador;

}
