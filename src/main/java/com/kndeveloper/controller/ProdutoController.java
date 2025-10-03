package com.kndeveloper.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kndeveloper.service.ProdutoService;


//Aqui aonde recebemos as requisições HTTP
//Ele é como o atendente da loja
@RestController  //Marca nossa classe como REST (Retorna um JSON)
@RequestMapping("/api/produtos") //Define o endpoint
public class ProdutoController {
    @Autowired //Detecta que nosso controller precisa de Service e cria uma única instância de Service (Singleton).
    private ProdutoService produtoService;
}
