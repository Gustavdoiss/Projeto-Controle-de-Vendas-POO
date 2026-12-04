package Modelos;

import Excecoes.PalavraInvalidaException;

import java.util.Locale;

public class Produto extends Dado {
    private String descricao;
    private double valorCompra;
    private double valorVenda;
    private int qntEstoque;
    private int estoqueMin;

    public Produto(String descricao, double valorCompra, double valorVenda, int qntEstoque, int estoqueMin) {
        if (descricao.length() > 30) {
            throw new PalavraInvalidaException("Descrição com mais de 30 caracteres!");
        }else if (descricao.contains(";")) {
            throw new PalavraInvalidaException("Descrição com caractere inválido!");
        }

        this.descricao = descricao;
        this.valorCompra = valorCompra;
        this.valorVenda = valorVenda;
        this.qntEstoque = qntEstoque;
        this.estoqueMin = estoqueMin;
    }

    public Produto(String[] atributos) {
        setCodigo(Integer.parseInt(atributos[0]));
        this.descricao = atributos[1];
        this.valorCompra = Double.parseDouble(atributos[2]);
        this.valorVenda = Double.parseDouble(atributos[3]);
        this.qntEstoque = Integer.parseInt(atributos[4]);
        this.estoqueMin = Integer.parseInt(atributos[5]);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%d;%s;%.2f;%.2f;%d;%d", this.getCodigo(), descricao, valorCompra, valorVenda, qntEstoque, estoqueMin);
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public void setValorCompra(double valorCompra) {
        this.valorCompra = valorCompra;
    }

    public double getValorVenda() {
        return valorVenda;
    }

    public void setValorVenda(double valorVenda) {
        this.valorVenda = valorVenda;
    }

    public int getQntEstoque() {
        return qntEstoque;
    }

    public void setQntEstoque(int qntEstoque) {
        this.qntEstoque = qntEstoque;
    }

    public int getEstoqueMin() {
        return estoqueMin;
    }

    public void setEstoqueMin(int estoqueMin) {
        this.estoqueMin = estoqueMin;
    }
}
