package com.agencia.viagens.repository;

import com.agencia.viagens.model.Destino;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class DestinoRepository {
    
    private final Map<Long, Destino> destinos = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);
    
    public DestinoRepository() {
        // Dados iniciais para teste
        salvar(new Destino(null, "Paris", "França", "Cidade Luz, capital da França", 5000.0));
        salvar(new Destino(null, "Tokyo", "Japão", "Cidade vibrante com mistura de tradição e modernidade", 7000.0));
        salvar(new Destino(null, "Rio de Janeiro", "Brasil", "Cidade maravilhosa com praias famosas", 3000.0));
        salvar(new Destino(null, "Nova York", "Estados Unidos", "A cidade que nunca dorme", 6000.0));
        salvar(new Destino(null, "Barcelona", "Espanha", "Cidade com arquitetura única e praias", 4500.0));
    }
    
    public Destino salvar(Destino destino) {
        if (destino.getId() == null) {
            destino.setId(idCounter.getAndIncrement());
        }
        destinos.put(destino.getId(), destino);
        return destino;
    }
    
    public List<Destino> buscarTodos() {
        return new ArrayList<>(destinos.values());
    }
    
    public Optional<Destino> buscarPorId(Long id) {
        return Optional.ofNullable(destinos.get(id));
    }
    
    public List<Destino> buscarPorNomeOuLocalizacao(String termo) {
        String termoLower = termo.toLowerCase();
        return destinos.values().stream()
                .filter(d -> d.getNome().toLowerCase().contains(termoLower) ||
                           d.getLocalizacao().toLowerCase().contains(termoLower))
                .collect(Collectors.toList());
    }
    
    public void deletar(Long id) {
        destinos.remove(id);
    }
    
    public boolean existe(Long id) {
        return destinos.containsKey(id);
    }
}