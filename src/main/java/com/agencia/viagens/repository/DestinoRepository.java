package com.agencia.viagens.repository;

import com.agencia.viagens.model.Destino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface DestinoRepository extends JpaRepository<Destino, Long> {

    // Buscar destinos por nome (contém)
    List<Destino> findByNomeContainingIgnoreCase(String nome);

    // Buscar destinos por localização
    List<Destino> findByLocalizacaoContainingIgnoreCase(String localizacao);

    // Buscar destinos com preço menor ou igual
    List<Destino> findByPrecoMedioLessThanEqual(BigDecimal preco);

    // Consulta personalizada JPQL
    @Query("SELECT d FROM Destino d WHERE d.precoMedio BETWEEN :precoMin AND :precoMax")
    List<Destino> findByPrecoMedioBetween(
            @Param("precoMin") BigDecimal precoMin,
            @Param("precoMax") BigDecimal precoMax
    );

    // Buscar destinos ordenados por preço
    List<Destino> findAllByOrderByPrecoMedioAsc();
}
