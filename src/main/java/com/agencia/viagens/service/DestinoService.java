package com.agencia.viagens.service;

import com.agencia.viagens.model.Destino;
import com.agencia.viagens.repository.DestinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DestinoService {
    
    @Autowired
    private DestinoRepository repository;
    
    /**
     * Cadastra um novo destino
     */
    public Destino cadastrarDestino(Destino destino) {
        validarDestino(destino);
        destino.setNotaAvaliacao(0.0);
        destino.setTotalAvaliacoes(0);
        return repository.salvar(destino);
    }
    
    /**
     * Lista todos os destinos
     */
    public List<Destino> listarTodos() {
        return repository.buscarTodos();
    }
    
    /**
     * Busca destino por ID
     */
    public Optional<Destino> buscarPorId(Long id) {
        return repository.buscarPorId(id);
    }
    
    /**
     * Pesquisa destinos por nome ou localização
     */
    public List<Destino> pesquisarDestinos(String termo) {
        if (termo == null || termo.trim().isEmpty()) {
            return repository.buscarTodos();
        }
        return repository.buscarPorNomeOuLocalizacao(termo);
    }
    
    /**
     * Avalia um destino com nota de 1 a 10
     */
    public Destino avaliarDestino(Long id, Double nota) {
        Destino destino = repository.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Destino não encontrado com ID: " + id));
        
        destino.atualizarAvaliacao(nota);
        return repository.salvar(destino);
    }
    
    /**
     * Atualiza informações de um destino
     */
    public Destino atualizarDestino(Long id, Destino destinoAtualizado) {
        Destino destino = repository.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Destino não encontrado com ID: " + id));
        
        validarDestino(destinoAtualizado);
        
        destino.setNome(destinoAtualizado.getNome());
        destino.setLocalizacao(destinoAtualizado.getLocalizacao());
        destino.setDescricao(destinoAtualizado.getDescricao());
        destino.setPrecoBase(destinoAtualizado.getPrecoBase());
        
        return repository.salvar(destino);
    }
    
    /**
     * Exclui um destino
     */
    public void excluirDestino(Long id) {
        if (!repository.existe(id)) {
            throw new RuntimeException("Destino não encontrado com ID: " + id);
        }
        repository.deletar(id);
    }
    
    /**
     * Valida os dados do destino
     */
    private void validarDestino(Destino destino) {
        if (destino.getNome() == null || destino.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do destino é obrigatório");
        }
        if (destino.getLocalizacao() == null || destino.getLocalizacao().trim().isEmpty()) {
            throw new IllegalArgumentException("Localização é obrigatória");
        }
        if (destino.getPrecoBase() == null || destino.getPrecoBase() <= 0) {
            throw new IllegalArgumentException("Preço base deve ser maior que zero");
        }
    }
}