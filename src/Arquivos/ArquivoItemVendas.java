package Arquivos;

import Modelos.ItemDeVenda;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class ArquivoItemVendas extends Arquivo {

    public ArquivoItemVendas(String arquivo) {
        super(arquivo);
    }

    public List<String> getItemsString() throws IOException {
        return Files.readAllLines(arquivo);
    }

    public void cadastrarProdutoNota(ItemDeVenda item) throws IOException {
        try {
            Files.writeString(arquivo,
                    item.toString() + "\n",
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        }catch (IOException error) {
            throw new IOException("Não foi possível registrar item de venda!");
        }
    }
}
