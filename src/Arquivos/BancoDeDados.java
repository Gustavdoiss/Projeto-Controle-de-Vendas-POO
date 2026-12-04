package Arquivos;

import Excecoes.RotaInvalidaException;
import Modelos.Dado;
import Modelos.ItemDeVenda;
import Modelos.Produto;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class BancoDeDados {
    private ArquivoClientes   clientes;
    private ArquivoVendas     vendas;
    private ArquivoItemVendas itemVendas;
    private ArquivoProdutos   produtos;

    public BancoDeDados(String arquivoClientes, String arquivoVendas, String arquivoItemVendas, String arquivoProdutos) {
        clientes = new ArquivoClientes(arquivoClientes);
        vendas = new ArquivoVendas(arquivoVendas);
        produtos = new ArquivoProdutos(arquivoProdutos);
        itemVendas = new ArquivoItemVendas(arquivoItemVendas);
    }

    public void cadastrar(String rota, Dado dado) throws IOException {
        if (rota.equals("cliente")) {
            clientes.cadastrar(dado);
        }else if (rota.equals("produto")) {
            produtos.cadastrar(dado);
        }else {
            throw new RotaInvalidaException("Rota de cadastro inválida! (cliente | produto) -> " + rota);
        }
    }

    public String consultar(String rota, int codigo) throws IOException {
        if (rota.equals("cliente")) {
            return clientes.consultar(codigo);
        }else  if (rota.equals("produto")) {
            return produtos.consultar(codigo);
        }else {
            throw new RotaInvalidaException("Rota de cadastro inválida! (cliente | produto) -> " + rota);
        }
    }

    public void excluir(String rota, int codigo) throws IOException {
        if (rota.equals("cliente")) {
            clientes.excluir(codigo, vendas.getVendasString());
        }else if (rota.equals("produto")) {
            produtos.excluir(codigo, itemVendas.getItemsString());
        }else {
            throw new RotaInvalidaException("Rota de cadastro inválida! (cliente | produto) -> " + rota);
        }
    }

    public void alterar(String rota, int codigo, Dado dado) throws IOException {
        if (rota.equals("cliente")) {
            clientes.alterar(codigo, dado);
        }else if (rota.equals("produto")) {
            produtos.alterar(codigo, dado);
        }else {
            throw new RotaInvalidaException("Rota de cadastro inválida! (cliente | produto) -> " + rota);
        }
    }

    public List<String> consultarProdutosIrregulares() throws IOException {
        return produtos.produtosIrregulares();
    }

    public List<String> consultarVendasPeriodo(LocalDate periodo1, LocalDate periodo2) throws IOException {
        return vendas.vendasPeriodo(periodo1, periodo2);
    }

    public String verificarVenda(Dado venda) throws IOException {
        return vendas.gerarNotaFiscal(venda, clientes);
    }

    public void vender(String notaFiscalDeVenda, List<ItemDeVenda> itemDeVendas) throws IOException {
        vendas.gravarVenda(notaFiscalDeVenda);

        for (ItemDeVenda item : itemDeVendas) {
            item.setCodigoVenda( Integer.parseInt(notaFiscalDeVenda.split(";")[0]));

            Produto produto = produtos.buscar(item.getCodigoProduto());
            produto.setQntEstoque(produto.getQntEstoque() - item.getQntVendida());

            produtos.alterar(produto.getCodigo(), produto);

            itemVendas.cadastrarProdutoNota(item);
        }
    }

    public ArquivoClientes getClientes() {
        return clientes;
    }

    public void setClientes(ArquivoClientes clientes) {
        this.clientes = clientes;
    }

    public ArquivoVendas getVendas() {
        return vendas;
    }

    public void setVendas(ArquivoVendas vendas) {
        this.vendas = vendas;
    }

    public ArquivoItemVendas getItemVendas() {
        return itemVendas;
    }

    public void setItemVendas(ArquivoItemVendas itemVendas) {
        this.itemVendas = itemVendas;
    }

    public ArquivoProdutos getProdutos() {
        return produtos;
    }

    public void setProdutos(ArquivoProdutos produtos) {
        this.produtos = produtos;
    }
}
