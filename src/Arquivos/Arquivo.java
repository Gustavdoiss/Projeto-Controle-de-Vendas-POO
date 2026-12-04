package Arquivos;

import Excecoes.ArquivoVazioException;
import Modelos.Dado;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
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

    public List<Dado> getDadosArquivo() throws IOException {
        List<String> dadosString;
        List<Dado> dados = new ArrayList<>();

        try {
            dadosString = Files.readAllLines(arquivo, StandardCharsets.UTF_8);

            if (dadosString.isEmpty()) throw new ArquivoVazioException("Arquivo sem dados preenchidos.");

            for (String dado : dadosString) {
                String[] atributos = dado.split(";");
                Class<?> classe = Class.forName("Modelos." + getNomeArquivo());
                Constructor<?> construtor = classe.getConstructor(java.lang.String[].class);
                dados.add((Dado) construtor.newInstance( (Object) atributos));
            }

        } catch (IOException | ClassNotFoundException | NoSuchMethodException | InstantiationException |
                 IllegalAccessException | InvocationTargetException erro) {
            throw new IOException("Erro ao ler dados do arquivo!\n" + erro);
        }

        return dados;
    }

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
