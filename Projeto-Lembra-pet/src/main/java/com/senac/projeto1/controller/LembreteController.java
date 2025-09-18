package com.senac.projeto1.controller;

import com.senac.projeto1.dto.Request.LembreteDTORequest;
import com.senac.projeto1.dto.Response.LembreteDTOResponse;
import com.senac.projeto1.entity.Lembrete;
import com.senac.projeto1.service.LembreteService;
import com.senac.projeto1.service.UsuarioService;
import com.senac.projeto1.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lembretes")
public class LembreteController {

    private final LembreteService lembreteService;
    private final UsuarioService usuarioService;
    private final CategoriaService categoriaService;

    @Autowired
    public LembreteController(LembreteService lembreteService, UsuarioService usuarioService, CategoriaService categoriaService) {
        this.lembreteService = lembreteService;
        this.usuarioService = usuarioService;
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<List<LembreteDTOResponse>> listar() {
        List<Lembrete> lembretes = lembreteService.listarTodos();
        List<LembreteDTOResponse> responseDTOs = lembretes.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<LembreteDTOResponse>> listarPorUsuario(@PathVariable Long usuarioId) {
        List<Lembrete> lembretes = lembreteService.listarPorUsuario(usuarioId);
        List<LembreteDTOResponse> responseDTOs = lembretes.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LembreteDTOResponse> buscar(@PathVariable Long id) {
        return lembreteService.buscarPorId(id)
                .map(this::convertToDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<LembreteDTOResponse> salvar(@RequestBody LembreteDTORequest requestDTO) {
        Lembrete lembrete = convertToEntity(requestDTO);
        Lembrete lembreteSalvo = lembreteService.salvar(lembrete);
        LembreteDTOResponse responseDTO = convertToDto(lembreteSalvo);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LembreteDTOResponse> atualizar(@PathVariable Long id, @RequestBody LembreteDTORequest requestDTO) {
        Lembrete lembrete = convertToEntity(requestDTO);
        Lembrete lembreteAtualizado = lembreteService.atualizar(id, lembrete);
        LembreteDTOResponse responseDTO = convertToDto(lembreteAtualizado);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        lembreteService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    private LembreteDTOResponse convertToDto(Lembrete lembrete) {
        LembreteDTOResponse dto = new LembreteDTOResponse();
        dto.setId(lembrete.getId());
        dto.setTitulo(lembrete.getTitulo());
        dto.setDescricao(lembrete.getDescricao());
        dto.setDataHora(lembrete.getDataHora());
        dto.setStatus(lembrete.getStatus());
        dto.setCriadoEm(lembrete.getCriadoEm());
        dto.setAtualizadoEm(lembrete.getAtualizadoEm());
        dto.setUsuarioId(lembrete.getUsuario().getId());
        dto.setCategoriaId(lembrete.getCategoria().getId());
        return dto;
    }

    private Lembrete convertToEntity(LembreteDTORequest dto) {
        Lembrete lembrete = new Lembrete();
        lembrete.setTitulo(dto.getTitulo());
        lembrete.setDescricao(dto.getDescricao());
        lembrete.setDataHora(dto.getDataHora());
        lembrete.setUsuario(usuarioService.buscarPorId(dto.getUsuarioId()).orElseThrow(() -> new RuntimeException("Usuário não encontrado")));
        lembrete.setCategoria(categoriaService.buscarPorId(dto.getCategoriaId()).orElseThrow(() -> new RuntimeException("Categoria não encontrada")));
        return lembrete;
    }
}