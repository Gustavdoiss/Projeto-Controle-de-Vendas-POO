package Arquivos;

import Excecoes.VendaInvalidaException;
import Modelos.Dado;
import Modelos.Venda;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ArquivoVendas extends Arquivo {
    public ArquivoVendas(String arquivo) {
        super(arquivo);
    }

    public List<String> getVendasString() throws IOException {
        return Files.readAllLines(arquivo);
    }

    private boolean vendaValida(Venda venda, ArquivoClientes arquivoClientes) throws IOException {
        boolean clienteCadastrado = false;

        boolean vencimentoValido = venda.getDataVencimento().isAfter(venda.getDataVenda());

        for (Dado dado : arquivoClientes.getDadosArquivo()) {
            if (dado.getCodigo() == venda.getCodigo()) {
                clienteCadastrado = true;
                break;
            }
        }

        return (clienteCadastrado && vencimentoValido);
    }

    public void gerarNotaFiscal(Dado venda, ArquivoClientes clientes) throws IOException {
        if (!vendaValida((Venda) venda, clientes)) throw new VendaInvalidaException("Vencimento e/ou cliente inválido(s)!");

        String notaIdentificada = getDadoIdentificado(venda);

        try {
            Files.writeString(
                    arquivo,
                    notaIdentificada + "\n",
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        }catch (IOException erro) {
            throw new IOException("Não foi possível encontrar emitir a Nota Fiscal!\n" + erro);
        }
    }

    public List<String> vendasPeriodo(LocalDate periodo1, LocalDate periodo2) throws IOException{
        List<String> vendasPeriodo = new ArrayList<>();

        for (Dado dado : getDadosArquivo()) {
            Venda venda = (Venda) dado;
            if (!venda.getDataVenda().isBefore(periodo1) && !venda.getDataVenda().isAfter(periodo2)) {
                vendasPeriodo.add(venda.toString());
            }
        }

        return vendasPeriodo;
    }
}
