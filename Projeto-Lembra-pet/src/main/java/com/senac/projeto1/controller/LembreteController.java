package com.senac.projeto1.controller;

import com.senac.projeto1.entity.Lembrete;
import com.senac.projeto1.service.LembreteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lembretes")
public class LembreteController {

    @Autowired
    private LembreteService lembreteService;

    @GetMapping
    public List<Lembrete> listar() {
        return lembreteService.listarTodos();
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Lembrete> listarPorUsuario(@PathVariable Long usuarioId) {
        return lembreteService.listarPorUsuario(usuarioId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Lembrete> buscar(@PathVariable Long id) {
        return lembreteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Lembrete salvar(@RequestBody Lembrete lembrete) {
        return lembreteService.salvar(lembrete);
    }

    @PutMapping("/{id}")
    public Lembrete atualizar(@PathVariable Long id, @RequestBody Lembrete lembrete) {
        return lembreteService.atualizar(id, lembrete);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        lembreteService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
