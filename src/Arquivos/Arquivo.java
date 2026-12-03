package Arquivos;

import Excecoes.ArquivoVazioException;
import Excecoes.CaminhoIncorretoException;
import Modelos.Dado;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public abstract class Arquivo {
    protected final Path arquivo;

    public Arquivo(String arquivo) {
        this.arquivo = Path.of(arquivo);
        try {
            if (this.arquivo.getParent() != null ) {
                Files.createDirectories(this.arquivo.getParent());
            }

            if (!Files.exists(this.arquivo)) Files.createFile(this.arquivo);
        }catch (IOException e){
            System.out.println("Erro na criação do arquivo ->\n"+ e);
        }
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
    
    public String getDadoIdentificado(Dado dado) throws IOException {
        String dadoIdentificado;

        try {
            List<Dado> dados = getDadosArquivo();
            dado.setCodigo(dados.size() + 1);
            dadoIdentificado = dado.toString();
        }catch (ArquivoVazioException erro){
            dado.setCodigo(1);
            dadoIdentificado = dado.toString();
        }
        
        return dadoIdentificado;
    }
}
