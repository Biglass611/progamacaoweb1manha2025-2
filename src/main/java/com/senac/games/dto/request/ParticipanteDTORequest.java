package com.senac.games.dto.request;

public class ParticipanteDTORequest {
    private String nome;
    private String email;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIndetifacao() {
        return indetifacao;
    }

    public void setIndetifacao(String indetifacao) {
        this.indetifacao = indetifacao;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    private String indetifacao;
    private String endereco;
    private int status;

}
