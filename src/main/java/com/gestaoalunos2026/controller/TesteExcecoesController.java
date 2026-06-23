package com.gestaoalunos2026.controller;

import com.gestaoalunos2026.exceptions.AcessoNaoAutorizadoException;
import com.gestaoalunos2026.exceptions.RequisicaoInvalidaException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//controller de testes para verificar os diferentes tipos de excecoes da aplicacao
@RestController
@RequestMapping("/teste")
public class TesteExcecoesController {

    //GET /teste/int/{v1}
    //se v1 for igual a "erro", dispara uma excecao interna generica (500)
    @GetMapping("/int/{v1}")
    public String testeErroInterno(@PathVariable String v1) {
        if (v1.equals("erro")) {
            throw new RuntimeException("Erro interno simulado pelo teste.");
        }
        return "Sem erro interno. Valor recebido: " + v1;
    }

    //GET /teste/bad/{v1}
    //se v1 for igual a "invalido", dispara RequisicaoInvalidaException (400)
    @GetMapping("/bad/{v1}")
    public String testeBadRequest(@PathVariable String v1) {
        if (v1.equals("invalido")) {
            throw new RequisicaoInvalidaException("Requisicao invalida simulada pelo teste.");
        }
        return "Requisicao valida. Valor recebido: " + v1;
    }

    //GET /teste/nao/{v1}
    //se v1 for igual a "bloqueado", dispara AcessoNaoAutorizadoException (401)
    @GetMapping("/nao/{v1}")
    public String testeNaoAutorizado(@PathVariable String v1) {
        if (v1.equals("bloqueado")) {
            throw new AcessoNaoAutorizadoException("Acesso nao autorizado simulado pelo teste.");
        }
        return "Acesso permitido. Valor recebido: " + v1;
    }
}
