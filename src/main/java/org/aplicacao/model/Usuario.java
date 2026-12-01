package org.aplicacao.model;


public class Usuario {
    private int id;
    private String nome;
    private String email;
    private String senha;
    private String endereco;

    public Usuario(String nome, String email, String senha,String endereco) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.endereco = endereco;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome.toUpperCase(); }
    public String getSenha() { return senha; }
    public String getEmail() { return email.toLowerCase(); }
    public String getEndereco() { return endereco; }
}


