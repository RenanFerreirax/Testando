package com.senac.projeto1.controller;

import com.senac.projeto1.entity.Notificacao;
import com.senac.projeto1.service.NotificacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notificacoes")
public class NotificacaoController {

    @Autowired
    private NotificacaoService notificacaoService;

    @GetMapping
    public List<Notificacao> listar() {
        return notificacaoService.listarTodos();
    }

    @GetMapping("/lembrete/{lembreteId}")
    public List<Notificacao> listarPorLembrete(@PathVariable Long lembreteId) {
        return notificacaoService.listarPorLembrete(lembreteId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Notificacao> buscar(@PathVariable Long id) {
        return notificacaoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Notificacao salvar(@RequestBody Notificacao notificacao) {
        return notificacaoService.salvar(notificacao);
    }

    @PutMapping("/{id}")
    public Notificacao atualizar(@PathVariable Long id, @RequestBody Notificacao notificacao) {
        return notificacaoService.atualizar(id, notificacao);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        notificacaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
