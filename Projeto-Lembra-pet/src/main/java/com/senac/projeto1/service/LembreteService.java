package com.senac.projeto1.service;
import com.senac.projeto1.entity.Lembrete;
import com.senac.projeto1.repository.LembreteRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class LembreteService {

    private LembreteRepository lembreteRepository;

    public List<Lembrete> listarLembrete() { return lembreteRepository.findAll(); }

    public LembreteService(LembreteRepository lembreteRepository) {
        this.lembreteRepository = lembreteRepository;
    }

    public List<Lembrete> listarTodos() {
    }

    public List<Lembrete> listarPorUsuario(Long usuarioId) {
    }

    public Lembrete salvar(Lembrete lembrete) {
    }

    public Lembrete atualizar(Long id, Lembrete lembrete) {
    }

    public void deletar(Long id) {
    }
}


