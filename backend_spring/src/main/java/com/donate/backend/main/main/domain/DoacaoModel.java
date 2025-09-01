package com.donate.backend.main.main.domain;

import java.time.LocalDateTime;

public class DoacaoModel {
    private int id;
    private UsuarioModel usuario;
    private BancoLeiteModel bancoDeLeite;
    private int quantidadeMl;
    private LocalDateTime dataDoacao;
    private String status;
    private LocalDateTime dataCriacao;

    // GETTERS e SETTERS MANUAIS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public UsuarioModel getUsuario() { return usuario; }
    public void setUsuario(UsuarioModel usuario) { this.usuario = usuario; }

    public BancoLeiteModel getBancoDeLeite() { return bancoDeLeite; }
    public void setBancoDeLeite(BancoLeiteModel bancoDeLeite) { this.bancoDeLeite = bancoDeLeite; }

    public int getQuantidadeMl() { return quantidadeMl; }
    public void setQuantidadeMl(int quantidadeMl) { this.quantidadeMl = quantidadeMl; }

    public LocalDateTime getDataDoacao() { return dataDoacao; }
    public void setDataDoacao(LocalDateTime dataDoacao) { this.dataDoacao = dataDoacao; } // ✅ SETTER CORRETO

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
}