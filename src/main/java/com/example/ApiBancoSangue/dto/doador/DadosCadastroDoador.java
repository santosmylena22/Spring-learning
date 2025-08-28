package com.example.ApiBancoSangue.dto.doador;

import java.time.LocalDate;

public record DadosCadastroDoador(String nome, String cpf, String telefone, LocalDate dataNascimento, Double peso, char sexo) {
}
