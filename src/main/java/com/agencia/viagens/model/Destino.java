package com.agencia.viagens.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Destino {
    
    private Long id;
    private String nome;
    private String localizacao;
    private String descricao;
    private Double precoBase;
    private Double notaAvaliacao;
    private Integer totalAvaliacoes;
    
    public Destino(Long id, String nome, String localizacao, String descricao, Double precoBase) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
        this.descricao = descricao;
        this.precoBase = precoBase;
        this.notaAvaliacao = 0.0;
        this.totalAvaliacoes = 0;
    }
    
    /**
     * Atualiza a média de avaliação com uma nova nota
     * @param novaNota Nota de 1 a 10
     */
    public void atualizarAvaliacao(Double novaNota) {
        if (novaNota < 1 || novaNota > 10) {
            throw new IllegalArgumentException("Nota deve estar entre 1 e 10");
        }
        
        double somaTotal = (this.notaAvaliacao * this.totalAvaliacoes) + novaNota;
        this.totalAvaliacoes++;
        this.notaAvaliacao = somaTotal / this.totalAvaliacoes;
    }
}