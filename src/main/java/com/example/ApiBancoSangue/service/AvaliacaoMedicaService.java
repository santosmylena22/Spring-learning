package com.example.ApiBancoSangue.service;

import com.example.ApiBancoSangue.dto.avaliacao.DadosAvaliacaoMedica;
import com.example.ApiBancoSangue.model.Doador;
import com.example.ApiBancoSangue.repository.AvaliacaoMedicaRepository;
import com.example.ApiBancoSangue.model.AvaliacaoMedica;
import com.example.ApiBancoSangue.repository.DoadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class AvaliacaoMedicaService {

    @Autowired
    private AvaliacaoMedicaRepository avaliacaoRepository;

    @Autowired
    private DoadorRepository doadorRepository;

    public AvaliacaoMedica avaliar(DadosAvaliacaoMedica dados) {
        Doador doador = doadorRepository.findById(dados.doadorId())
                .orElseThrow(() -> new RuntimeException("Doador não encontrado"));

        boolean apto = dados.peso() >= 50 && dados.pressaoSistolica() < 140;

        AvaliacaoMedica avaliacao = AvaliacaoMedica.builder()
                .peso(dados.peso())
                .altura(dados.altura())
                .temperatura(dados.temperatura())
                .pressaoSistolica(dados.pressaoSistolica())
                .pressaoDiastolica(dados.pressaoDiastolica())
                .apto(apto)
                .dataAvaliacao(LocalDate.now())
                .doador(doador)
                .build();

        return avaliacaoRepository.save(avaliacao);
    }
}
