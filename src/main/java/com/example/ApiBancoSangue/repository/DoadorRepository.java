package com.example.ApiBancoSangue.repository;

import com.example.ApiBancoSangue.model.Doador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoadorRepository extends JpaRepository<Doador, Long> {
}
