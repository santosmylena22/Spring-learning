package com.example.ApiBancoSangue.repository;

import com.example.ApiBancoSangue.model.Doacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoacaoRepository extends JpaRepository<Doacao, Long> {
}
