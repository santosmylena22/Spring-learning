package com.example.ApiBancoSangue.model;

import com.example.ApiBancoSangue.model.enums.StatusDoacao;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Table(name = "tb_doacao")
@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Doacao {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataColeta;
    private Double volumeColetado;
    private String responsavelTecnico;

    @ManyToOne
    private Doador doador;

    @Enumerated(EnumType.STRING)
    private StatusDoacao status;
}
