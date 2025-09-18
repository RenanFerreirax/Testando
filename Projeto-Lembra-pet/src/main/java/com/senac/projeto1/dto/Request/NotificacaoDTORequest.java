package com.senac.projeto1.dto.Request;


import java.time.LocalDateTime;


public class NotificacaoDTORequest {
    private LocalDateTime statusEnviadoEm;
    private int statusEnvio;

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

    private Long lembreteId;
}