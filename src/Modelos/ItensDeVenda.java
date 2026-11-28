package Modelos;

public class ItensDeVenda {
    private Venda venda;
    private Produto produto;
    private int qntVendida;
    private double precoPago;

    public ItensDeVenda(Venda venda, Produto produto, int qntVendida, double precoPago) {
        this.venda = venda;
        this.produto = produto;
        this.qntVendida = qntVendida;
        this.precoPago = precoPago;
    }

    @Override
    public String toString() {
        return String.format("{ codigo: %d, codigoProduto: %d, qtdeVendida: %d, precoPago: %.2f}", venda.getCodigo(), produto.getCodigo(), qntVendida, precoPago);
    }

    public Venda getVenda() {
        return venda;
    }

    public void setVenda(Venda venda) {
        this.venda = venda;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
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
