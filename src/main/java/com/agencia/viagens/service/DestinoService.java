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
        return repository.save(destino);
    }

    /**
     * Lista todos os destinos
     */
    public List<Destino> listarTodos() {
        return repository.findAll();
    }

    /**
     * Busca destino por ID
     */
    public Optional<Destino> buscarPorId(Long id) {
        return repository.findById(id);
    }

    /**
     * Pesquisa destinos por nome ou localização
     */
    public List<Destino> pesquisarDestinos(String termo) {
        if (termo == null || termo.trim().isEmpty()) {
            return repository.findAll();
        }
        // Aqui assumimos que o repository tem métodos customizados
        return repository.findByNomeContainingIgnoreCase(termo);
    }

    /**
     * Atualiza informações de um destino
     */
    public Destino atualizarDestino(Long id, Destino destinoAtualizado) {
        Destino destino = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Destino não encontrado com ID: " + id));

        validarDestino(destinoAtualizado);

        destino.setNome(destinoAtualizado.getNome());
        destino.setLocalizacao(destinoAtualizado.getLocalizacao());
        destino.setDescricao(destinoAtualizado.getDescricao());
        destino.setPrecoMedio(destinoAtualizado.getPrecoMedio());

        return repository.save(destino);
    }

    /**
     * Exclui um destino
     */
    public void excluirDestino(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Destino não encontrado com ID: " + id);
        }
        repository.deleteById(id);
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
        if (destino.getPrecoMedio() == null || destino.getPrecoMedio().doubleValue() <= 0) {
            throw new IllegalArgumentException("Preço médio deve ser maior que zero");
        }
    }
}