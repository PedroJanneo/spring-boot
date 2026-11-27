package com.example.meu_primeiro_springboot.model;
import jakarta.persistence.*;

@Entity // dizer que precisa ser persistida pelo jarkata e criar o banco (entidade)
@Table(name = "produtos") // criar tabela
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // gerar automatico
    private Long id;

    private String nome;
    private double preco;

    public Produto() {

    }

    public Produto( String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
