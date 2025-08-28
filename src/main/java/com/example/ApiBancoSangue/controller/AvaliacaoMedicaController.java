package com.example.ApiBancoSangue.controller;

import com.example.ApiBancoSangue.dto.avaliacao.DadosAvaliacaoMedica;
import com.example.ApiBancoSangue.model.AvaliacaoMedica;
import com.example.ApiBancoSangue.service.AvaliacaoMedicaService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/avaliacao")
@RequiredArgsConstructor
public class AvaliacaoMedicaController {

    @Autowired
    private AvaliacaoMedicaService avaliacaoMedicaService;

    @PostMapping
    public AvaliacaoMedica registrar(@RequestBody DadosAvaliacaoMedica dados) {
        return avaliacaoMedicaService.avaliar(dados);
    }

}
