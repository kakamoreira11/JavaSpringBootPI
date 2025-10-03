package com.kndeveloper.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@DemoApplication
@AllArgsConstructor
@NoArgsConstructor
public class Produto {
        private Long id;
    private String nome;
    private Double preco;
    private Double estoque;
    private String categoria;

    public Produto(int i, String nome2, double preco2, double estoque2, String categoria2) {
        
    }

    public int getId() {
        throw new UnsupportedOperationException("Unimplemented method 'getId'");
    }

    public Object getCategoria() {
        throw new UnsupportedOperationException("Unimplemented method 'getCategoria'");
    }

    public void setId(int i) {
        throw new UnsupportedOperationException("Unimplemented method 'setId'");
    }
    
}