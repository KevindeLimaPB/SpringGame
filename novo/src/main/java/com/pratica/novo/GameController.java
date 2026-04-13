package com.pratica.novo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/jogos") // Todas as rotas aqui começam com /jogos
public class GameController {

    @Autowired 
    private GameRepository repository;
    private GameService service;

    @PostMapping
    public ResponseEntity<Game> salvar(@Valid @RequestBody Game g) {
        Game game = repository.save(g);//salva automatico, comando do Spring Date JPA pronto
        return ResponseEntity.status(201).body(game);
    }

    @GetMapping
    public List<Game> listar() {
        return repository.findAll();//busca tudo q esta no banco
    }

    @GetMapping("/contar")
    public int contars() {
        return  service.contar();
    }

    @PostMapping("/lista")
    public ResponseEntity<List<Game>> listaVarios(@Valid @RequestBody List<Game> lista) {
        List<Game> salvo = repository.saveAll(lista);
        return ResponseEntity.status(201).body(salvo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Game> buscaID(@PathVariable int id) {
        return repository.findById(id)
        .map(jogo -> ResponseEntity.ok(jogo))
        .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscarPlan/{plantaforma}")
    public List<Game> buscarPlantaforma(@PathVariable String plantaforma){
        return repository.findByPlataforma(plantaforma);
    }

    @GetMapping("/titulo/{titul}")
    public List<Game> buscarTitulo(@PathVariable String titul) {
        return repository.findByTitulo(titul);
    }

    @GetMapping("/frase/{complemento}")
    public ResponseEntity<List<Game>> completar(@PathVariable String complemento) {

     List<Game> re = repository.findByTituloContainingIgnoreCase(complemento);

     return ResponseEntity.ok(re);
           
    }

    @GetMapping("/fraseP/{completar}")
    public ResponseEntity<List<Game>> completarP(@PathVariable String completar){

        List<Game> resultado = repository.findByPlataformaContainingIgnoreCase(completar);

        return ResponseEntity.ok(resultado);
    }
    
    

    @DeleteMapping("/remov/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();//404
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();//204 sem conteudo
    }

    @GetMapping("/infor")
    public String inforExtra(@RequestHeader("User-Agent") String UserGame){
        return "seu nevageador: " + UserGame;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarSenha (
        @PathVariable int id,
        @RequestHeader("Admin-Token") String token){

            if ("123456".equals(token)) {
                service.delete(id);
                return ResponseEntity.noContent().build();
            }else{
                return ResponseEntity.status(403).build();
            }
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Game> putAtualizar(@PathVariable int id,@Valid @RequestBody Game g ) {
            if (!repository.existsById(id)) {
                    return ResponseEntity.notFound().build();
            }
            g.setId(id);//add
            Game dadosAtt = repository.save(g);//salve

            return ResponseEntity.ok(dadosAtt);
    }
    @GetMapping("/infiltro")
    public List<Game> infiltro(@RequestParam String plantaforma){
        return service.buscarPorPlantaforma(plantaforma);
    }
}