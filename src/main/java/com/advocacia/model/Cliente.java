package com.advocacia.model;

public class Cliente {
    private int id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private String areaProcesso;
    private String numeroProcesso;
    private String status;
    private String observacoes;

    public Cliente() {}

    public Cliente(int id, String nome, String cpf, String telefone, String email,
                   String areaProcesso, String numeroProcesso, String status, String observacoes) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
        this.areaProcesso = areaProcesso;
        this.numeroProcesso = numeroProcesso;
        this.status = status;
        this.observacoes = observacoes;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAreaProcesso() { return areaProcesso; }
    public void setAreaProcesso(String areaProcesso) { this.areaProcesso = areaProcesso; }

    public String getNumeroProcesso() { return numeroProcesso; }
    public void setNumeroProcesso(String numeroProcesso) { this.numeroProcesso = numeroProcesso; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    @Override
    public String toString() {
        return id + ";" + nome + ";" + cpf + ";" + telefone + ";" + email + ";"
                + areaProcesso + ";" + numeroProcesso + ";" + status + ";" + observacoes;
    }
}
