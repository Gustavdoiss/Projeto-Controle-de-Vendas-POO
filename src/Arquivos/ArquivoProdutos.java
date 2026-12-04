package Arquivos;

import Excecoes.AssociadoVendaException;
import Excecoes.CodigoDesconhecidoException;
import Modelos.Produto;
import Modelos.Dado;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class ArquivoProdutos extends Arquivo implements ManutencaoArquivos {
    public ArquivoProdutos(String arquivo) {
        super(arquivo);
    }

    @Override
    public void cadastrar(Dado produto) throws IOException {
        String produtoIdentificado = getDadoIdentificado(produto);

        try {
            Files.writeString(
                    arquivo,
                    produtoIdentificado + "\n",
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        }catch (IOException erro) {
            throw new IOException("Não foi possível encontrar cadastrar o Produto!\n" + erro);
        }
    }

    @Override
    public String consultar(int codigo) throws IOException {
        try {
            for (Dado produto : getDadosArquivo()) {
                Produto c = (Produto) produto;
                if (c.getCodigo() == codigo) {
                    return String.format("Produto %s:\n%s", c.getCodigo(), c);
                }
            }

            throw new CodigoDesconhecidoException("Produto não encontrado no banco de dados");
        }catch (IOException error) {
            throw new IOException("Não foi possível consultar o Produto!\n" + error);
        }
    }

    public Produto buscar(int codigo) throws IOException {
        for (Dado dado : getDadosArquivo()) {
            if (dado.getCodigo() == codigo) return (Produto) dado;
        }
        throw new CodigoDesconhecidoException("Produto não encontrado no banco de dados");
    }

    public boolean produtoCompravel(int codigo, int quantidade) throws IOException {
        for (Dado dado : getDadosArquivo()) {
            Produto produto = (Produto) dado;
            if (produto.getCodigo() == codigo) {
                return produto.getQntEstoque() >= quantidade;
            }
        }

        throw new CodigoDesconhecidoException("Produto não encontrado no banco de dados");
    }

    public List<String> produtosIrregulares() throws IOException {
        List<String> produtosIrregulares = new ArrayList<>();

        for (Dado dado : getDadosArquivo()) {
            Produto produto = (Produto) dado;
            if (produto.getQntEstoque() < produto.getEstoqueMin()) produtosIrregulares.add(produto.toString());
        }

        return produtosIrregulares;
    }

    @Override
    public void excluir(int codigo, List<String> items) throws IOException {
        try {
            List<Dado> produtos = getDadosArquivo();
            List<String> produtosString = new ArrayList<>();
            boolean found = false;

            for (Dado produto : produtos) {
                Produto c = (Produto) produto;
                if (c.getCodigo() == codigo) {
                    for (String venda : items) {
                        String[] atributosItems = venda.split(";");
                        if (atributosItems[1].equals(String.valueOf(codigo))) {
                            throw new AssociadoVendaException("Produto associado à venda Nº " + atributosItems[0]);
                        }
                    }
                    found = true;
                    continue;
                }
                produtosString.add(produto.toString());
            }

            if (!found) throw new CodigoDesconhecidoException("Produto não encontrado no banco de dados");

            sobrescreverArquivo(produtosString);
        }catch (IOException error) {
            throw new IOException("Não foi possível excluir o dado!\n" + error);
        }
    }

    @Override
    public void alterar(int codigo, Dado novoProduto) throws IOException {
        try {
            List<Dado> produtos = getDadosArquivo();
            List<String> produtosString = new ArrayList<>();
            boolean found = false;

            for (Dado produto : produtos) {
                Produto c = (Produto) produto;
                if (c.getCodigo() == codigo) {
                    novoProduto.setCodigo(codigo);
                    produtos.set(produtos.indexOf(c), novoProduto);
                    produtosString.add(novoProduto.toString());
                    found = true;
                    continue;
                }
                produtosString.add(produto.toString());
            }

            sobrescreverArquivo(produtosString);

            if (!found) throw new CodigoDesconhecidoException("Produto não encontrado no banco de dados");
        }catch (IOException error) {
            throw new IOException("Não foi possível excluir o dado!\n" + error);
        }
    }
}
