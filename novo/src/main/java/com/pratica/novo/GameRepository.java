package com.pratica.novo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository//informa ao H2
public interface GameRepository extends JpaRepository<Game, Integer>{
    //O JPA ele cria ja o bsuca,lista,deleta para o usuario

    //busca Plantaforma
    List<Game> findByPlataforma(String plantaforma);

    List<Game> findByPlataformaContainingIgnoreCase(String completar);

    //busca titulo
    List<Game> findByTitulo(String titulo);

    
    List<Game> findByTituloContainingIgnoreCase(String complemento);
    
} 