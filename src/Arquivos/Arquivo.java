package Arquivos;

import Excecoes.ArquivoVazioException;
import Excecoes.CaminhoIncorretoException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class Arquivo {
    private final Path arquivo;

    public Arquivo(String arquivo) {
        this.arquivo = Path.of(arquivo);
    }

    public String getNomeArquivo() {
        String nomeArquivoExtensao = arquivo.getFileName().toString();
        return nomeArquivoExtensao.substring(0, nomeArquivoExtensao.lastIndexOf('.') - 1);
    }

    public Path getArquivo() {
        return arquivo;
    }

    public void cadastrar(String conteudo) throws CaminhoIncorretoException {
        try {
            Files.writeString(
                    arquivo,
                    conteudo,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        }catch (IOException erro) {
            throw new CaminhoIncorretoException("Não foi possível encontrar cadastrar o dado!\n" + erro.getMessage());
        }
    }

    public String consultar(int codigo) throws CaminhoIncorretoException {
        try {
            List<String> dados = Files.readAllLines(arquivo, StandardCharsets.UTF_8);

            if (dados.isEmpty()) throw new ArquivoVazioException("Arquivo sem dados preenchidos.");

            for (String dado : dados) {
                String[] atributos = dado.split(";");
                if (atributos[0].equals(String.valueOf(codigo))) {
                    return String.format("%s:\n%s", getNomeArquivo(), dado);
                }
            }

            return null;
        }catch (IOException error) {
            throw new CaminhoIncorretoException("Não foi possível encontrar consultar o dado!\n" + error.getMessage());
        }
    }
}
