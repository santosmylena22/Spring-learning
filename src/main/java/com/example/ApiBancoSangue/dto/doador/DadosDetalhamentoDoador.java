package com.example.ApiBancoSangue.dto.doador;

import com.example.ApiBancoSangue.model.enums.TipoSanguineo;

import java.time.LocalDate;

public record DadosDetalhamentoDoador(
        Long id,
        String nome,
        String cpf,
        String telefone,
        LocalDate dataNascimento,
        Double peso,
        String sexo,
        TipoSanguineo tipoSanguineo
) {
}
