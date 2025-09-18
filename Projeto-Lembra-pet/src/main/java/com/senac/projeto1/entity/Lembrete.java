package com.senac.projeto1.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "lembrete")

public class Lembrete {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lembrete_id")
    private Long id;

    @Column(name = "lembrete_titulo")
    private String titulo;

    @Column(name = "lembrete_descricao")
    private String descricao;

    @Column(name = "lembrete_data_hora")
    private LocalDateTime dataHora;

    @Column(name = "lembrete_status")
    private int status;

    @Column(name = "lembrete_criado_em")
    private LocalDateTime criadoEm;

    @Column(name = "lembrete_atualizado_em")
    private LocalDateTime atualizadoEm;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Categoria usuario;

    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria; // O Lombok usa este campo para gerar os métodos

    @OneToMany(mappedBy = "lembrete")
    private Set<Notificacao> notificacoes;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    public LocalDateTime getAtualizadoEm() {
        return atualizadoEm;
    }

    public void setAtualizadoEm(LocalDateTime atualizadoEm) {
        this.atualizadoEm = atualizadoEm;
    }

    public Categoria getUsuario() {
        return usuario;
    }

    public void setUsuario(Categoria usuario) {
        this.usuario = usuario;
    }

    public void setUsuario(Usuario usuárioNãoEncontrado) {

    }
}