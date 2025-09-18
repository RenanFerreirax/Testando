package com.senac.projeto1.dto.Response;

import java.time.LocalDateTime;


public class NotificacaoDTOResponse {
    private Long id;
    private LocalDateTime statusEnviadoEm;
    private int statusEnvio;
    private Long lembreteId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public Long getLembreteId() {
        return lembreteId;
    }

    public void setLembreteId(Long lembreteId) {
        this.lembreteId = lembreteId;
    }
}