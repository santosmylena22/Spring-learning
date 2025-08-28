package com.example.ApiBancoSangue.controller;

import com.example.ApiBancoSangue.dto.doacao.DadosDoacao;
import com.example.ApiBancoSangue.model.Doacao;
import com.example.ApiBancoSangue.service.DoacaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/doacao")
@RequiredArgsConstructor
public class DoacaoController {

    @Autowired
    private DoacaoService service;

    @PostMapping
    public Doacao registrar(@RequestBody DadosDoacao dados) {
        return service.registrar(dados);
    }


}
