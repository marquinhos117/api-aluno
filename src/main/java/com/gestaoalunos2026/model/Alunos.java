package com.gestaoalunos2026.model;

import java.io.Serializable;
import java.util.Objects;

//entidade principal que representa um aluno no sistema
public class Alunos implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String nome;
    private String sobrenome;
    private String endereco;
    private String cpf;
    private String numeroMatricula;
    private String curso;
    private String periodo;

    //construtor padrao obrigatorio
    public Alunos() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNumeroMatricula() {
        return numeroMatricula;
    }

    public void setNumeroMatricula(String numeroMatricula) {
        this.numeroMatricula = numeroMatricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    //equals e hashCode baseados em todos os atributos
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Alunos alunos = (Alunos) o;
        return Objects.equals(id, alunos.id) &&
               Objects.equals(nome, alunos.nome) &&
               Objects.equals(sobrenome, alunos.sobrenome) &&
               Objects.equals(endereco, alunos.endereco) &&
               Objects.equals(cpf, alunos.cpf) &&
               Objects.equals(numeroMatricula, alunos.numeroMatricula) &&
               Objects.equals(curso, alunos.curso) &&
               Objects.equals(periodo, alunos.periodo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, sobrenome, endereco, cpf, numeroMatricula, curso, periodo);
    }
}
