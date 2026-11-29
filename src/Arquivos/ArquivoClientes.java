package Arquivos;

import Excecoes.ArquivoVazioException;
import Excecoes.AssociadoVendaException;
import Excecoes.CaminhoIncorretoException;
import Excecoes.CodigoDesconhecidoException;
import Modelos.Cliente;
import Modelos.Dado;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class ArquivoClientes extends Arquivo implements ManutencaoArquivos {
    public ArquivoClientes(String arquivo) {
        super(arquivo);
    }

    public List<Dado> getDadosArquivo() throws IOException {
        List<String> dadosString;
        List<Dado> dados = new ArrayList<>();

        try {
            dadosString = Files.readAllLines(arquivo, StandardCharsets.UTF_8);

            if (dadosString.isEmpty()) throw new ArquivoVazioException("Arquivo sem dados preenchidos.");

            for (String dado : dadosString) {
                String[] atributos = dado.split(";");
                dados.add(new Cliente(atributos));
            }

        } catch (IOException erro) {
            throw new IOException("Erro ao ler dados do arquivo!\n" + erro.getMessage());
        }

        return dados;
    }

    @Override
    public String consultar(int codigo) throws IOException {
        try {
            for (Dado cliente : getDadosArquivo()) {
                Cliente c = (Cliente) cliente;
                if (c.getCodigo() == codigo) {
                    return String.format("Cliente %s:\n%s", c.getCodigo(), c);
                }
            }

            return null;
        }catch (IOException error) {
            throw new IOException("Não foi possível consultar o Cliente!\n" + error.getMessage());
        }
    }

    @Override
    public void cadastrar(String conteudo) throws IOException {
        try {
            Files.writeString(
                    arquivo,
                    conteudo + "\n",
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        }catch (IOException erro) {
            throw new IOException("Não foi possível encontrar cadastrar o Cliente!\n" + erro.getMessage());
        }
    }

    @Override
    public void excluir(int codigo, List<String> vendas) throws IOException, AssociadoVendaException, CodigoDesconhecidoException {
        try {
            List<Dado> clientes = getDadosArquivo();
            List<String> clientesString = new ArrayList<>();
            boolean found = false;

            for (Dado cliente : clientes) {
                Cliente c = (Cliente) cliente;
                if (c.getCodigo() == codigo) {
                    for (String venda : vendas) {
                        String[] atributosVenda = venda.split(";");
                        if (atributosVenda[3].equals(String.valueOf(codigo))) {
                            throw new AssociadoVendaException("Arquivo associado à venda Nº " + atributosVenda[0]);
                        }
                    }
                    found = true;
                    continue;
                }
                clientesString.add(cliente.toString());
            }

            if (!found) throw new CodigoDesconhecidoException("Cliente não encontrado no banco de dados");

            sobrescreverArquivo(clientesString);
        }catch (IOException error) {
            throw new IOException("Não foi possível excluir o dado!\n" + error);
        }
    }

    @Override
    public void alterar(int codigo, Dado novoCliente) throws IOException {
        try {
            List<Dado> clientes = getDadosArquivo();
            List<String> clientesString = new ArrayList<>();
            boolean found = false;

            for (Dado cliente : clientes) {
                Cliente c = (Cliente) cliente;
                if (c.getCodigo() == codigo) {
                    novoCliente.setCodigo(codigo);
                    clientes.set(clientes.indexOf(c), novoCliente);
                    clientesString.add(novoCliente.toString());
                    found = true;
                    continue;
                }
                clientesString.add(cliente.toString());
            }

            sobrescreverArquivo(clientesString);

            if (!found) throw new CodigoDesconhecidoException("Cliente não encontrado no banco de dados");
        }catch (IOException error) {
            throw new IOException("Não foi possível excluir o dado!\n" + error.getMessage());
        }
    }
}
