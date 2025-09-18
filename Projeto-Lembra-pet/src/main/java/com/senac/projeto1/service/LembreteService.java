package com.senac.projeto1.service;

import com.senac.projeto1.entity.Lembrete;
import com.senac.projeto1.entity.Usuario;
import com.senac.projeto1.repository.LembreteRepository;
import com.senac.projeto1.repository.UsuarioRepository;
import com.senac.projeto1.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LembreteService {

    private final LembreteRepository lembreteRepository;
    private final UsuarioRepository usuarioRepository;
    private final CategoriaRepository categoriaRepository;

    @Autowired
    public LembreteService(LembreteRepository lembreteRepository, UsuarioRepository usuarioRepository, CategoriaRepository categoriaRepository) {
        this.lembreteRepository = lembreteRepository;
        this.usuarioRepository = usuarioRepository;
        this.categoriaRepository = categoriaRepository;
    }

    // Listar todos os lembretes
    public List<Lembrete> listarTodos() {
        return lembreteRepository.findAll();
    }

    // Listar lembretes por usuário
    public List<Lembrete> listarPorUsuario(Long usuarioId) {
        // Assume que existe um método findByUsuarioId no LembreteRepository
        return lembreteRepository.findByUsuarioId(usuarioId);
    }

    // Buscar lembrete por ID
    public Optional<Lembrete> buscarPorId(Long id) {
        return lembreteRepository.findById(id);
    }

    // Salvar um novo lembrete
    public Lembrete salvar(Lembrete lembrete) {
        lembrete.setCriadoEm(LocalDateTime.now());
        lembrete.setAtualizadoEm(LocalDateTime.now());
        lembrete.setStatus(0); // 0 = PENDENTE, conforme a lógica do seu banco de dados
        return lembreteRepository.save(lembrete);
    }

    // Atualizar um lembrete existente
    public Lembrete atualizar(Long id, Lembrete lembreteDetalhes) {
        Lembrete lembrete = lembreteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lembrete não encontrado com o ID: " + id));

        // Atualiza os campos
        lembrete.setTitulo(lembreteDetalhes.getTitulo());
        lembrete.setDescricao(lembreteDetalhes.getDescricao());
        lembrete.setDataHora(lembreteDetalhes.getDataHora());
        lembrete.setAtualizadoEm(LocalDateTime.now());

        return lembreteRepository.save(lembrete);
    }

    // Deletar um lembrete
    public void deletar(Long id) {
        Lembrete lembrete = lembreteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lembrete não encontrado com o ID: " + id));
        lembreteRepository.delete(lembrete);
    }
}