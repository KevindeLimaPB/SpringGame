package com.pratica.novo;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class GameService {
    private List<Game> listaGames = new ArrayList<>();
    private int contador = 1;

    public void adicionar(Game game) {
        game.setId(contador++);
        listaGames.add(game);
    }

    public List<Game> buscarTodos() {
        return listaGames;
    }

    public int contar(){
        return listaGames.size();
    }

    public List<Game> buscarID(int id){
        return listaGames.stream()
        .filter(g -> g.getId().equals(id))
        .toList();
    }

    public Boolean delete(int id){
        return listaGames.removeIf(g -> g.getId().equals(id));
    }

    public Game put(int id, Game g){
        return listaGames.stream()
        .filter(game -> game.getId() == id)
        .findFirst()//ele pega o id
        .map(jogoExistente -> {//o mapeamento faz a arte
            jogoExistente.setPlataforma(g.getPlataforma());
            return jogoExistente;
        })
        .orElseThrow(() -> new RuntimeException("jogo não encontrado"));
    }

    public List<Game> buscarPorPlantaforma(String plantaforma){
        return listaGames.stream()
        .filter(g -> g.getPlataforma().equalsIgnoreCase(plantaforma))//aqui ele se infiltro
        .toList();
    }
}