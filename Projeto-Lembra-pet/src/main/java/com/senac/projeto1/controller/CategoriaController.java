package com.senac.projeto1.controller;

import java.util.List;
import java.util.stream.Collectors;

import com.senac.projeto1.dto.Request.CategoriaDTORequest;
import com.senac.projeto1.dto.Response.CategoriaDTOResponse;
import com.senac.projeto1.entity.Categoria;
import com.senac.projeto1.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public List<CategoriaDTOResponse> listar() {
        return categoriaService.listarTodos().stream()
                .map(c -> new CategoriaDTOResponse(c.getId(), c.getNome()))
                .collect(Collectors.toList());
    }

    @GetMapping("/buscar/{id}")
    public ResponseEntity<CategoriaDTOResponse> buscar(@PathVariable Long id) {
        return categoriaService.buscarPorId(id)
                .map(c -> ResponseEntity.ok(new CategoriaDTOResponse(c.getId(), c.getNome())))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CategoriaDTOResponse> salvar(@RequestBody CategoriaDTORequest request) {
        Categoria categoria = new Categoria();
        categoria.setNome(request.getNome());
        Categoria salvo = categoriaService.salvar(categoria);
        return ResponseEntity.ok(new CategoriaDTOResponse(salvo.getId(), salvo.getNome()));
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<CategoriaDTOResponse> atualizar(@PathVariable Long id, @RequestBody CategoriaDTORequest request) {
        Categoria categoria = new Categoria();
        categoria.setNome(request.getNome());
        Categoria atualizado = categoriaService.atualizar(id, categoria);
        return ResponseEntity.ok(new CategoriaDTOResponse(atualizado.getId(), atualizado.getNome()));
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        categoriaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
