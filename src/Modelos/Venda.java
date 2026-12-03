package Modelos;

import java.text.DateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

public class Venda extends Dado {
    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private LocalDate    dataVenda;
    private LocalDate dataVencimento;
    private String  tipo;
    private int codigoCliente;

    public Venda(String dataVencimento, String tipo, int codigoCliente) {
        this.dataVenda = LocalDate.now();
        this.dataVencimento = LocalDate.parse(dataVencimento, formato);
        this.tipo = tipo;
        this.codigoCliente = codigoCliente;
    }

    public Venda(String tipo) {
        if (tipo.equals("Prazo")) {
            throw new IllegalArgumentException("Tipo Prazo requer informar codigo de cliente e data de vencimento!");
        }

        this.dataVenda = LocalDate.now();
        this.dataVencimento = LocalDate.now();
        this.tipo = tipo;
        this.codigoCliente = -1;
    }

    public Venda(String[] atributos) {
        setCodigo(Integer.parseInt(atributos[0]));
        this.dataVenda = LocalDate.parse(atributos[1], formato);
        this.dataVencimento = LocalDate.parse(atributos[2], formato);
        this.tipo = atributos[3];
        this.codigoCliente = Integer.parseInt(atributos[4]);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%d;%s;%s;%d;%s", this.getCodigo(), this.dataVenda.toString(), tipo, this.codigoCliente, this.dataVencimento);
    }

    @Override
    public Dado stringToDado(String dado) {
        return null;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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
