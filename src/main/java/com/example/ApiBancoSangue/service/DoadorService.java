package com.example.ApiBancoSangue.service;

import com.example.ApiBancoSangue.dto.doador.DadosCadastroDoador;
import com.example.ApiBancoSangue.dto.doador.DadosListagemDoador;
import com.example.ApiBancoSangue.model.Doador;
import com.example.ApiBancoSangue.repository.DoadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoadorService {

    @Autowired
    private DoadorRepository repository;

    public Doador salvar(DadosCadastroDoador dados) {
        Doador doador = Doador.builder()
                .nome(dados.nome())
                .cpf(dados.cpf())
                .telefone(dados.telefone())
                .dataNascimento(dados.dataNascimento())
                .peso(dados.peso())
                .sexo(dados.sexo())
                .build();
        return repository.save(doador);
    }

    public List<DadosListagemDoador> listar() {
        return repository.findAll().stream()
                .map(d -> new DadosListagemDoador(d.getId(), d.getNome(),
                        d.getTipoSanguineo() != null ? d.getTipoSanguineo().name() : "Não definido"))
                .toList();
    }
}
