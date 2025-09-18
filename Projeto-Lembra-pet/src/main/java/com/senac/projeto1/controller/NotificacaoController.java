package com.senac.projeto1.controller;

import com.senac.projeto1.dto.Request.NotificacaoDTORequest;
import com.senac.projeto1.dto.Response.NotificacaoDTOResponse;
import com.senac.projeto1.entity.Lembrete;
import com.senac.projeto1.entity.Notificacao;
import com.senac.projeto1.service.LembreteService;
import com.senac.projeto1.service.NotificacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/notificacoes")
public class NotificacaoController {

    private final NotificacaoService notificacaoService;
    private final LembreteService lembreteService;

    @Autowired
    public NotificacaoController(NotificacaoService notificacaoService, LembreteService lembreteService) {
        this.notificacaoService = notificacaoService;
        this.lembreteService = lembreteService;
    }

    @GetMapping
    public ResponseEntity<List<NotificacaoDTOResponse>> listar() {
        List<Notificacao> notificacoes = notificacaoService.listarTodos();
        List<NotificacaoDTOResponse> responseDTOs = notificacoes.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/lembrete/{lembreteId}")
    public ResponseEntity<List<NotificacaoDTOResponse>> listarPorLembrete(@PathVariable Long lembreteId) {
        List<Notificacao> notificacoes = notificacaoService.listarPorLembrete(lembreteId);
        List<NotificacaoDTOResponse> responseDTOs = notificacoes.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotificacaoDTOResponse> buscar(@PathVariable Long id) {
        return notificacaoService.buscarPorId(id)
                .map(this::convertToDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<NotificacaoDTOResponse> salvar(@RequestBody NotificacaoDTORequest requestDTO) {
        Notificacao notificacao = convertToEntity(requestDTO);
        Notificacao notificacaoSalva = notificacaoService.salvar(notificacao);
        NotificacaoDTOResponse responseDTO = convertToDto(notificacaoSalva);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NotificacaoDTOResponse> atualizar(@PathVariable Long id, @RequestBody NotificacaoDTORequest requestDTO) {
        Notificacao notificacao = convertToEntity(requestDTO);
        Notificacao notificacaoAtualizada = notificacaoService.atualizar(id, notificacao);
        NotificacaoDTOResponse responseDTO = convertToDto(notificacaoAtualizada);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        notificacaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    private NotificacaoDTOResponse convertToDto(Notificacao notificacao) {
        NotificacaoDTOResponse dto = new NotificacaoDTOResponse();
        dto.setId(notificacao.getId());
        dto.setStatusEnviadoEm(notificacao.getStatusEnviadoEm());
        dto.setStatusEnvio(notificacao.getStatusEnvio());
        dto.setLembreteId(notificacao.getLembrete().getId());
        return dto;
    }

    private Notificacao convertToEntity(NotificacaoDTORequest dto) {
        Notificacao notificacao = new Notificacao();
        notificacao.setStatusEnviadoEm(dto.getStatusEnviadoEm());
        notificacao.setStatusEnvio(dto.getStatusEnvio());
        Lembrete lembrete = lembreteService.buscarPorId(dto.getLembreteId())
                .orElseThrow(() -> new RuntimeException("Lembrete não encontrado com o ID: " + dto.getLembreteId()));
        notificacao.setLembrete(lembrete.getCategoria());
        return notificacao;
    }
}