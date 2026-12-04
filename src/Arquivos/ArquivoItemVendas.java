package Arquivos;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class ArquivoItemVendas extends Arquivo {

    public ArquivoItemVendas(String arquivo) {
        super(arquivo);
    }

    public List<String> getItemsString() throws IOException {
        return Files.readAllLines(arquivo);
    }

    public void cadastrarProdutoNota(int codigoProduto) {

    }
}
