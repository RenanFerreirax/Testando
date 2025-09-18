package com.senac.projeto1.service;

import com.senac.projeto1.entity.Usuario;
import com.senac.projeto1.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public Usuario salvar(Usuario usuario) {
        // Lógica de negócio para definir campos antes de salvar
        usuario.setDataCriacao(LocalDateTime.now());
        usuario.setStatus(1); // 1 = ativo
        // Adicionar lógica de criptografia de senha aqui
        return usuarioRepository.save(usuario);
    }

    public Usuario atualizar(Long id, Usuario usuarioDetalhes) {
        // Busca o usuário existente ou lança uma exceção
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o ID: " + id));

        // Atualiza os campos do usuário existente com os novos detalhes
        usuario.setNome(usuarioDetalhes.getNome());
        usuario.setEmail(usuarioDetalhes.getEmail());
        if (usuarioDetalhes.getSenha() != null) {
            usuario.setSenha(usuarioDetalhes.getSenha());
        }

        return usuarioRepository.save(usuario);
    }

    public void deletar(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o ID: " + id));
        usuarioRepository.delete(usuario);
    }

    public Optional<Usuario> findByEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }
}