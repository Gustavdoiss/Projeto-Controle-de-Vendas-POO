package Modelos;

import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

public class Venda extends Dado {
    protected static final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private LocalDate    dataVenda;
    private LocalDate dataVencimento;
    private final String  tipo;
    private int codigoCliente;

    public Venda(LocalDate dataVenda, LocalDate dataVencimento, String tipo, int codigoCliente) {
        this.dataVenda = dataVenda;
        this.dataVencimento = dataVencimento;
        this.tipo = tipo;
        this.codigoCliente = codigoCliente;
    }

    public Venda(String[] atributos) {
        setCodigo(Integer.parseInt(atributos[0]));
        this.dataVenda = LocalDate.parse(atributos[1], formato);
        this.tipo = atributos[2];
        this.codigoCliente = Integer.parseInt(atributos[3]);
        this.dataVencimento = LocalDate.parse(atributos[4], formato);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%d;%s;%s;%d;%s", this.getCodigo(), this.dataVenda.format(formato), tipo, this.codigoCliente, this.dataVencimento.format(formato));
    }

    public String getTipo() {
        return tipo;
    }

    public DateTimeFormatter getFormato() {
        return formato;
    }

    public LocalDate getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDate dataVenda) {
        this.dataVenda = dataVenda;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public int getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(int codigoCliente) {
        this.codigoCliente = codigoCliente;
    }
}
