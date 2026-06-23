package com.gestaoalunos2026.services;

import com.gestaoalunos2026.model.Alunos;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

//camada de servico que contem as regras da aplicacao
//operacoes simuladas com dados mockados, sem banco de dados
@Service
public class AlunoService {

    //busca um aluno pelo id (simulado)
    public Alunos buscarPorId(String id) {
        Alunos aluno = new Alunos();
        aluno.setId(Long.parseLong(id));
        aluno.setNome("Carlos");
        aluno.setSobrenome("Souza");
        aluno.setEndereco("Rua das Flores, 123");
        aluno.setCpf("123.456.789-00");
        aluno.setNumeroMatricula("MAT-2026-001");
        aluno.setCurso("Analise e Desenvolvimento de Sistemas");
        aluno.setPeriodo("3 semestre");
        return aluno;
    }

    //retorna uma lista mockada de alunos
    public List<Alunos> buscarTodas() {
        List<Alunos> lista = new ArrayList<>();

        Alunos a1 = new Alunos();
        a1.setId(1L);
        a1.setNome("Carlos");
        a1.setSobrenome("Souza");
        a1.setEndereco("Rua das Flores, 123");
        a1.setCpf("123.456.789-00");
        a1.setNumeroMatricula("MAT-2026-001");
        a1.setCurso("Analise e Desenvolvimento de Sistemas");
        a1.setPeriodo("3 semestre");

        Alunos a2 = new Alunos();
        a2.setId(2L);
        a2.setNome("Maria");
        a2.setSobrenome("Oliveira");
        a2.setEndereco("Av. Brasil, 456");
        a2.setCpf("987.654.321-00");
        a2.setNumeroMatricula("MAT-2026-002");
        a2.setCurso("Ciencia da Computacao");
        a2.setPeriodo("1 semestre");

        lista.add(a1);
        lista.add(a2);
        return lista;
    }

    //simula a criacao de um novo aluno
    public Alunos criar(Alunos aluno) {
        aluno.setId(3L); //id simulado que viria do banco
        return aluno;
    }

    //simula a atualizacao de um aluno existente
    public Alunos atualizar(Alunos aluno) {
        return aluno;
    }

    //simula a remocao de um aluno pelo id
    public void deletar(String id) {
        //sem banco de dados, nao ha nada a deletar de verdade
        System.out.println("Aluno com id " + id + " removido.");
    }
}
