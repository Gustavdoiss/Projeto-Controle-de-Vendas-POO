package Arquivos;

import Modelos.Dado;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class ArquivoItemVendas extends Arquivo {

    public ArquivoItemVendas(String arquivo) {
        super(arquivo);
    }

    @Override
    public List<Dado> getDadosArquivo() throws IOException {
        return List.of();
    }

    public List<String> getItemsString() throws IOException {
        return Files.readAllLines(arquivo);
    }
}
