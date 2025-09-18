package com.senac.projeto1.service;

import com.senac.projeto1.entity.Notificacao;
import com.senac.projeto1.repository.LembreteRepository;
import com.senac.projeto1.repository.NotificacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class NotificacaoService {

    private final NotificacaoRepository notificacaoRepository;
    private final LembreteRepository lembreteRepository;

    @Autowired
    public NotificacaoService(NotificacaoRepository notificacaoRepository, LembreteRepository lembreteRepository) {
        this.notificacaoRepository = notificacaoRepository;
        this.lembreteRepository = lembreteRepository;
    }

    public List<Notificacao> listarTodos() {
        return notificacaoRepository.findAll();
    }

    public List<Notificacao> listarPorLembrete(Long lembreteId) {
        return notificacaoRepository.findByLembreteId(lembreteId);
    }

    public Optional<Notificacao> buscarPorId(Long id) {
        return notificacaoRepository.findById(id);
    }

    public Notificacao salvar(Notificacao notificacao) {
        notificacao.setStatusEnvio(0); // 0 = AGENDADA, 1 = ENVIADA, 2 = FALHOU
        notificacao.setStatusEnviadoEm(LocalDateTime.now());
        return notificacaoRepository.save(notificacao);
    }

    public Notificacao atualizar(Long id, Notificacao notificacaoDetalhes) {
        Notificacao notificacao = notificacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificação não encontrada com o ID: " + id));

        notificacao.setStatusEnvio(notificacaoDetalhes.getStatusEnvio());
        notificacao.setStatusEnviadoEm(notificacaoDetalhes.getStatusEnviadoEm());

        return notificacaoRepository.save(notificacao);
    }

    public void deletar(Long id) {
        Notificacao notificacao = notificacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificação não encontrada com o ID: " + id));
        notificacaoRepository.delete(notificacao);
    }
}