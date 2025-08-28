package com.example.ApiBancoSangue.model;
import com.example.ApiBancoSangue.model.enums.TipoSanguineo;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "tb_doadores")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Doador {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String cpf;
    private String telefone;
    private LocalDate dataNascimento;
    private Double peso;
    private char sexo;

    @Enumerated(EnumType.STRING)
    private TipoSanguineo tipoSanguineo;

    @OneToMany(mappedBy = "doador", cascade = CascadeType.ALL)
    List<Doacao> doacoes;


}
