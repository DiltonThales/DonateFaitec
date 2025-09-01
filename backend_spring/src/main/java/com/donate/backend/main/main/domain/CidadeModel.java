package com.donate.backend.main.main.domain;

public class CidadeModel {
    private int id;
    private String nome;
    private String estado;

    // GETTERS e SETTERS MANUAIS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}