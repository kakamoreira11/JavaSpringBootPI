package com.kndeveloper.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.kndeveloper.model.Produto;

//Aqui fica nossa lógica - cérebro da nossa api
//Pense nele como gerente da loja

@Service //Marca nossa classe como componente
//de serviço (camada de negócios)

public class ProdutoService {
    private List<Produto> bancoDeDados = new ArrayList<>();

    public ProdutoService(){
        bancoDeDados.add(new Produto(1, "Notebook", 4000.00, 15.00, "Eletronico"));
    }

    //listar nossos produtos
    public List<Produto> listarProdutos(){
        return new ArrayList<>(bancoDeDados);
    }

    // 1. Buscar produto por ID
    public Optional<Produto> buscarPorId(int id) {
        return bancoDeDados.stream()
                .filter(produto -> produto.getId() == id)
                .findFirst();
    }

    // 2. Buscar produtos por categoria
    public List<Produto> buscarPorCategoria(String categoria) {
        return bancoDeDados.stream().filter(produto -> produto.getCategoria() != null &&((String) produto.getCategoria()).equalsIgnoreCase(categoria)).toList();
    }

    // 3. Cadastrar um novo produto
    public Produto cadastrarProduto(Produto produto) {
        int nextId = 0;
        // Gera um ID automático para o novo produto
        produto.setId(nextId++);
        bancoDeDados.add(produto);
        return produto;
    }

}
