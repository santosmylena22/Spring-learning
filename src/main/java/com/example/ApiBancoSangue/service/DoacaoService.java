package com.example.ApiBancoSangue.service;

import com.example.ApiBancoSangue.dto.doacao.DadosDoacao;
import com.example.ApiBancoSangue.model.Doador;
import com.example.ApiBancoSangue.model.enums.StatusDoacao;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.ApiBancoSangue.repository.DoacaoRepository;
import com.example.ApiBancoSangue.repository.DoadorRepository;
import com.example.ApiBancoSangue.model.Doacao;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class DoacaoService {

    @Autowired
    private DoacaoRepository doacaoRepository;

    @Autowired
    private DoadorRepository doadorRepository;

    public Doacao registrar(DadosDoacao dados) {
        Doador doador = doadorRepository.findById(dados.doadorId())
                .orElseThrow(() -> new RuntimeException("Doador não encontrado"));

        Doacao doacao = Doacao.builder()
                .doador(doador)
                .volumeColetado(dados.volumeColetado())
                .responsavelTecnico(dados.responsavelTecnico())
                .dataColeta(LocalDate.now())
                .status(StatusDoacao.CONCLUIDA)
                .build();

        return doacaoRepository.save(doacao);
    }
}
