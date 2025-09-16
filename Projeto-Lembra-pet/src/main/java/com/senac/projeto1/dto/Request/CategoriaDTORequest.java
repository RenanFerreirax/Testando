package com.senac.projeto1.dto.Request;

public class CategoriaDTORequest {
    private String nome;
    private String descricao;

    public CategoriaDTORequest() {}

    public CategoriaDTORequest(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
