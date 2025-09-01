package com.donate.backend.main.main.domain;

import java.time.LocalDateTime;

public class UsuarioModel {
    private int id;
    private String nome;
    private String email;
    private String senha;
    private String telefone;
    private String cpf;
    private Boolean doadora;
    private Boolean receptora;
    private Boolean profissional;
    private Double latitude;
    private Double longitude;
    private LocalDateTime dataCriacao;
    private CidadeModel cidade;

    // GETTERS e SETTERS MANUAIS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; } // ✅ GETTER CORRETO
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public Boolean getDoadora() { return doadora; }
    public void setDoadora(Boolean doadora) { this.doadora = doadora; }

    public Boolean getReceptora() { return receptora; }
    public void setReceptora(Boolean receptora) { this.receptora = receptora; }

    public Boolean getProfissional() { return profissional; }
    public void setProfissional(Boolean profissional) { this.profissional = profissional; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }

    public CidadeModel getCidade() { return cidade; }
    public void setCidade(CidadeModel cidade) { this.cidade = cidade; }
}