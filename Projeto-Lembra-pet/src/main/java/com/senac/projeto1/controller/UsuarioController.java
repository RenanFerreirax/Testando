package com.senac.projeto1.controller;

import com.senac.projeto1.dto.Request.UsuarioDTORequest;
import com.senac.projeto1.dto.Response.UsuarioDTOResponse;
import com.senac.projeto1.entity.Usuario;
import com.senac.projeto1.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDTOResponse>> listar() {
        List<Usuario> usuarios = usuarioService.listarTodos();
        List<UsuarioDTOResponse> responseDTOs = usuarios.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTOResponse> buscar(@PathVariable Long id) {
        return usuarioService.buscarPorId(id)
                .map(this::convertToDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UsuarioDTOResponse> salvar(@RequestBody UsuarioDTORequest requestDTO) {
        Usuario usuario = convertToEntity(requestDTO);
        Usuario usuarioSalvo = usuarioService.salvar(usuario);
        UsuarioDTOResponse responseDTO = convertToDto(usuarioSalvo);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTOResponse> atualizar(@PathVariable Long id, @RequestBody UsuarioDTORequest requestDTO) {
        Usuario usuario = convertToEntity(requestDTO);
        Usuario usuarioAtualizado = usuarioService.atualizar(id, usuario);
        UsuarioDTOResponse responseDTO = convertToDto(usuarioAtualizado);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        usuarioService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    private UsuarioDTOResponse convertToDto(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        UsuarioDTOResponse dto = new UsuarioDTOResponse();
        dto.setId(usuario.getId());
        dto.setNome(usuario.getNome());
        dto.setEmail(usuario.getEmail());
        dto.setDataCriacao(usuario.getDataCriacao());
        dto.setStatus(usuario.getStatus());
        return dto;
    }

    private Usuario convertToEntity(UsuarioDTORequest dto) {
        if (dto == null) {
            return null;
        }
        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(dto.getSenha());
        return usuario;
    }
}