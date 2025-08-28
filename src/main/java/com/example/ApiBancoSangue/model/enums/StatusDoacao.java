package com.example.ApiBancoSangue.model.enums;

import jakarta.persistence.Table;

@Table(name = "Status-doacao")
public enum StatusDoacao {
    PENDENTE,
    CONCLUIDA,
    REJEITADA
}
