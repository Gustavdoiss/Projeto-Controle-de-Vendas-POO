package Arquivos;

import Modelos.Dado;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class ArquivoVendas extends Arquivo {
    public ArquivoVendas(String arquivo) {
        super(arquivo);
    }

    @Override
    public List<Dado> getDadosArquivo() throws IOException {
        return List.of();
    }

    public List<String> getVendasString() throws IOException {
        return Files.readAllLines(arquivo);
    }

}
