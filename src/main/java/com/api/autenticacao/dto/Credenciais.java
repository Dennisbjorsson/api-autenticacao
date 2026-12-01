package com.api.autenticacao.dto;

public class Credenciais {

    private String usuario;
    private String senha;

    public Credenciais() {
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
