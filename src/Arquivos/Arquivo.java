package Arquivos;

import Excecoes.CaminhoIncorretoException;
import Modelos.Dado;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public abstract class Arquivo {
    protected final Path arquivo;

    public Arquivo(String arquivo) {
        this.arquivo = Path.of(arquivo);
    }

    public void sobrescreverArquivo(List<String> dados) throws IOException {
        Files.write(
                arquivo,
                dados,
                StandardCharsets.UTF_8
        );
    }

    public String getNomeArquivo() {
        String nomeArquivoExtensao = arquivo.getFileName().toString();
        return nomeArquivoExtensao.substring(0, nomeArquivoExtensao.lastIndexOf('.') - 1);
    }

    public Path getArquivo() {
        return arquivo;
    }

    public abstract List<Dado> getDadosArquivo() throws IOException;
}
