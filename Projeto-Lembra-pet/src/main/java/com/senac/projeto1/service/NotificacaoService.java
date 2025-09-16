package com.senac.projeto1.service;

import com.senac.projeto1.entity.Notificacao;
import com.senac.projeto1.repository.NotificacaoRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class NotificacaoService {


    private NotificacaoRepository notificacaoRepository;

    public List<Notificacao> listarNotificacao() { return notificacaoRepository.findAll(); }


    public NotificacaoService(NotificacaoRepository notificacaoRepository) {
        this.notificacaoRepository = notificacaoRepository;
    }
}
