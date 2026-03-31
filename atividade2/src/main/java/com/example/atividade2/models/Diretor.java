package com.example.atividade2.models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Diretor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String nome;

    //um diretor para muitos filmes
    @OneToMany(mappedBy = "diretor")
    private List<Filme> filmes;

    //construtor vazio
    public Diretor() {

    }

    //construtor com parametro
    public Diretor(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    //getter e setter

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Long setId(Long id) {
        return this.id = id;
    }

    public String setNome(String nome) {
        return this.nome = nome;
    }

    //get dos filmes
    public List<Filme> getFilmes() {
        return filmes;
    }
}
