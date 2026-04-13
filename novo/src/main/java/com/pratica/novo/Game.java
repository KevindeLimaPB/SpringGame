package com.pratica.novo;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.persistence.*;

@Entity//diz q a classe é uma tabela
public class Game {//esse nome tem q ser igual no JSON
    @Id//diz q é o Id, chave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)//cria a chave, gera o id sozinho
    private Integer id;

    @NotBlank(message = "Tem que coloca um título!")
    private String titulo;

    @NotBlank(message = "A Plantaforma é obrigatória")
    private String plataforma;

    @Min(value = 1950, message = "O jogo é muito antigo!, tem que ser maior que 1950.")
    private int ano;

  
    public Game() {}

    
    public Game(Integer id, String titulo, String plataforma, int ano) {
        this.id = id;
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.ano = ano;
    }

    public Integer getId(){return id; }
    public void setId(Integer id){this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }
}