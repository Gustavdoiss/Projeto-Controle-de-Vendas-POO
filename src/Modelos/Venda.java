package Modelos;

import java.util.Date;

public class Venda extends Dado {
    private Date    dataVenda;
    private Date    dataVencimento;
    private String  tipo;
    private Cliente cliente;

    public Venda(Date dataVenda, Date dataVencimento, String tipo, Cliente cliente) {
        this.dataVenda = dataVenda;
        this.dataVencimento = dataVencimento;
        this.tipo = tipo;
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return String.format("{ codigo: %d, dataVenda: %s, tipo: %s, codigoCliente: %d, dataVencimento: %s}", this.getCodigo(), this.dataVenda.toString(), tipo, this.cliente.getCodigo(), this.dataVencimento);
    }

    @Override
    public Dado stringToDado(String dado) {
        return null;
    }

    public Date getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(Date dataVenda) {
        this.dataVenda = dataVenda;
    }

    public Date getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(Date dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
