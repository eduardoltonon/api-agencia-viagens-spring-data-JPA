package com.agencia.viagens.controller;

import com.agencia.viagens.model.Destino;
import com.agencia.viagens.service.DestinoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/destinos")
public class DestinoController {

    @Autowired
    private DestinoService service;

    /**
     * Endpoint 1: Cadastrar novo destino
     * POST /api/destinos
     */
    @PostMapping
    public ResponseEntity<Destino> cadastrarDestino(@RequestBody Destino destino) {
        try {
            Destino novoDestino = service.cadastrarDestino(destino);
            return ResponseEntity.status(HttpStatus.CREATED).body(novoDestino);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Endpoint 2: Listar todos os destinos
     * GET /api/destinos
     */
    @GetMapping
    public ResponseEntity<List<Destino>> listarDestinos() {
        List<Destino> destinos = service.listarTodos();
        return ResponseEntity.ok(destinos);
    }

    /**
     * Endpoint 3: Pesquisar destinos por nome ou localização
     * GET /api/destinos/pesquisar?termo=Paris
     */
    @GetMapping("/pesquisar")
    public ResponseEntity<List<Destino>> pesquisarDestinos(@RequestParam(required = false) String termo) {
        List<Destino> destinos = service.pesquisarDestinos(termo);
        return ResponseEntity.ok(destinos);
    }

    /**
     * Endpoint 4: Visualizar informações detalhadas de um destino
     * GET /api/destinos/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Destino> buscarDestinoPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint 5: Avaliar destino (PATCH)
     * PATCH /api/destinos/{id}/avaliar
     * Body: { "nota": 8.5 }
     */
    @PatchMapping("/{id}/avaliar")
    public ResponseEntity<Destino> avaliarDestino(@PathVariable Long id, @RequestBody Map<String, Double> body) {
        try {
            Double nota = body.get("nota");
            if (nota == null) {
                return ResponseEntity.badRequest().build();
            }
            Destino destino = service.avaliarDestino(id, nota);
            return ResponseEntity.ok(destino);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Atualizar destino completo (PUT)
     * PUT /api/destinos/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Destino> atualizarDestino(@PathVariable Long id, @RequestBody Destino destino) {
        try {
            Destino destinoAtualizado = service.atualizarDestino(id, destino);
            return ResponseEntity.ok(destinoAtualizado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Endpoint 6: Excluir destino
     * DELETE /api/destinos/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirDestino(@PathVariable Long id) {
        try {
            service.excluirDestino(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}