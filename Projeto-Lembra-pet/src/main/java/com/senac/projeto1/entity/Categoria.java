package com.senac.projeto1.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "categoria")
public class Categoria {
    private Categoria categoria;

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

    public Set<Lembrete> getLembretes() {
        return lembretes;
    }

    public void setLembretes(Set<Lembrete> lembretes) {
        this.lembretes = lembretes;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "categoria_id")
    private Long id;

    @Column(name = "categoria_nome")
    private String nome;

    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL)
    private Set<Lembrete>lembretes;

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}


