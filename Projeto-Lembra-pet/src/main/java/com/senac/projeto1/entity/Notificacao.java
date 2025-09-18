package com.senac.projeto1.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notificacao")

public class Notificacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "notificacao_id")
    private Long id;

    @Column(name = "notificacao_status_enviado_em")
    private LocalDateTime statusEnviadoEm;

    @Column(name = "notificacao_status_envio")
    private int statusEnvio;

    @ManyToOne
    @JoinColumn(name = "lembrete_id", nullable = false)
    private Categoria lembrete;

    public LocalDateTime getStatusEnviadoEm() {
        return statusEnviadoEm;
    }

    public void setStatusEnviadoEm(LocalDateTime statusEnviadoEm) {
        this.statusEnviadoEm = statusEnviadoEm;
    }

    public int getStatusEnvio() {
        return statusEnvio;
    }

    public void setStatusEnvio(int statusEnvio) {
        this.statusEnvio = statusEnvio;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Categoria getLembrete() {
        return lembrete.getCategoria();
    }

    public void setLembrete(Categoria lembrete) {
        this.lembrete = lembrete;
    }
}