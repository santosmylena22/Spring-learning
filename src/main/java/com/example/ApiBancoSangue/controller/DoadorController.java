package com.example.ApiBancoSangue.controller;

import com.example.ApiBancoSangue.dto.doador.DadosCadastroDoador;
import com.example.ApiBancoSangue.dto.doador.DadosListagemDoador;
import com.example.ApiBancoSangue.model.Doador;
import com.example.ApiBancoSangue.service.DoadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/doadores")
public class DoadorController {

    @Autowired
    private DoadorService service;

    @PostMapping
    public Doador cadastrar(@RequestBody DadosCadastroDoador dados) {
        return service.salvar(dados);
    }

    @GetMapping
    public List<DadosListagemDoador> listar() {
        return service.listar();
    }
}
