package com.agencia.viagens.controller;

import com.agencia.viagens.model.Destino;
import com.agencia.viagens.repository.DestinoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/destinos")
public class DestinoController {

    @Autowired
    private DestinoRepository destinoRepository;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<Destino>> listarTodos() {
        List<Destino> destinos = destinoRepository.findAll();
        return ResponseEntity.ok(destinos);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<Destino> buscarPorId(@PathVariable Long id) {
        Optional<Destino> destino = destinoRepository.findById(id);
        return destino.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar/nome/{nome}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<Destino>> buscarPorNome(@PathVariable String nome) {
        List<Destino> destinos = destinoRepository.findByNomeContainingIgnoreCase(nome);
        return ResponseEntity.ok(destinos);
    }

    @GetMapping("/buscar/localizacao/{localizacao}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<Destino>> buscarPorLocalizacao(@PathVariable String localizacao) {
        List<Destino> destinos = destinoRepository.findByLocalizacaoContainingIgnoreCase(localizacao);
        return ResponseEntity.ok(destinos);
    }

    @GetMapping("/buscar/preco")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<Destino>> buscarPorFaixaPreco(
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {
        List<Destino> destinos = destinoRepository.findByPrecoMedioBetween(min, max);
        return ResponseEntity.ok(destinos);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Destino> criar(@Valid @RequestBody Destino destino) {
        Destino novoDestino = destinoRepository.save(destino);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoDestino);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Destino> atualizar(@PathVariable Long id, @Valid @RequestBody Destino destinoAtualizado) {
        Optional<Destino> destinoExistente = destinoRepository.findById(id);

        if (destinoExistente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Destino destino = destinoExistente.get();
        destino.setNome(destinoAtualizado.getNome());
        destino.setLocalizacao(destinoAtualizado.getLocalizacao());
        destino.setDescricao(destinoAtualizado.getDescricao());
        destino.setPrecoMedio(destinoAtualizado.getPrecoMedio());

        Destino destinoSalvo = destinoRepository.save(destino);
        return ResponseEntity.ok(destinoSalvo);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        Optional<Destino> destino = destinoRepository.findById(id);

        if (destino.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        destinoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}