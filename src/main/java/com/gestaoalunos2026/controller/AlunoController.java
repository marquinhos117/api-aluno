package com.gestaoalunos2026.controller;

import com.gestaoalunos2026.model.Alunos;
import com.gestaoalunos2026.services.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//controller principal com os endpoints de CRUD de alunos
@RestController
@RequestMapping("/aluno")
public class AlunoController {

    //injecao de dependencia do service
    @Autowired
    private AlunoService alunoService;

    //GET /aluno/{id} - busca um aluno pelo id
    @GetMapping("/{id}")
    public Alunos buscarPorId(@PathVariable String id) {
        return alunoService.buscarPorId(id);
    }

    //GET /aluno - retorna todos os alunos
    @GetMapping
    public List<Alunos> buscarTodas() {
        return alunoService.buscarTodas();
    }

    //POST /aluno - cria um novo aluno
    @PostMapping(
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Alunos criar(@RequestBody Alunos aluno) {
        return alunoService.criar(aluno);
    }

    //PUT /aluno - atualiza um aluno existente
    @PutMapping(
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Alunos atualizar(@RequestBody Alunos aluno) {
        return alunoService.atualizar(aluno);
    }

    //DELETE /aluno/{id} - remove um aluno pelo id
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable String id) {
        alunoService.deletar(id);
    }
}
