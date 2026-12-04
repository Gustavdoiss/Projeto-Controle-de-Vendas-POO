package Modelos;

import java.util.Locale;

public class ItensDeVenda {
    private int codigoVenda, codigoProduto, qntVendida;
    private double precoPago;

    public ItensDeVenda(int codigoVenda, int codigoProduto, int qntVendida, double precoPago) {
        this.codigoVenda = codigoVenda;
        this.codigoProduto = codigoProduto;
        this.qntVendida = qntVendida;
        this.precoPago = precoPago;
    }

    public ItensDeVenda(String[] atributos) {
        this.codigoVenda = Integer.parseInt(atributos[0]);
        this.codigoProduto = Integer.parseInt(atributos[1]);
        this.qntVendida = Integer.parseInt(atributos[2]);
        this.precoPago = Double.parseDouble(atributos[3]);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%d;%d;%d;%.2f", codigoVenda, codigoProduto, qntVendida, precoPago);
    }

    public int getCodigoVenda() {
        return codigoVenda;
    }

    public void setCodigoVenda(int codigoVenda) {
        this.codigoVenda = codigoVenda;
    }

    public int getCodigoProduto() {
        return codigoProduto;
    }

    public void setCodigoProduto(int codigoProduto) {
        this.codigoProduto = codigoProduto;
    }

    public int getQntVendida() {
        return qntVendida;
    }

    public void setQntVendida(int qntVendida) {
        this.qntVendida = qntVendida;
    }

    public double getPrecoPago() {
        return precoPago;
    }

    public void setPrecoPago(double precoPago) {
        this.precoPago = precoPago;
    }
}
