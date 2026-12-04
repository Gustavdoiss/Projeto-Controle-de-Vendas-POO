package Modelos;

import Excecoes.PalavraInvalidaException;

import java.util.Locale;

public class Cliente extends Dado {
    private String nome;
    private String endereco;
    private String telefone;

    public Cliente(String nome, String endereco, String telefone) {
        if (nome.contains(";") || endereco.contains(";") || telefone.contains(";")) throw new PalavraInvalidaException("Palavra(s) com caratere(s) inválido(s)!");
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public Cliente(String[] atributos) {
        setCodigo(Integer.parseInt(atributos[0]));
        this.nome = atributos[1];
        this.endereco = atributos[2];
        this.telefone = atributos[3];
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%d;%s;%s;%s", this.getCodigo(), nome, endereco, telefone);
    }
}
