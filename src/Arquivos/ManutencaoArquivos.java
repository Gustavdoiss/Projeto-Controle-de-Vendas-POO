package Arquivos;

import Excecoes.CaminhoIncorretoException;
import Modelos.Dado;

import java.io.IOException;
import java.util.List;

public interface ManutencaoArquivos {
     void cadastrar(String conteudo) throws IOException;
     String consultar(int codigo) throws IOException;
     void excluir(int codigo, List<String> vendas) throws IOException ;
     void alterar(int codigo, Dado dado) throws IOException;
}