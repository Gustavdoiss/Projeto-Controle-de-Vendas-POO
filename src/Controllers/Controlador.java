package Controllers;

import Modelos.Dado;

public interface Controlador {
    static String cadastrar(Dado dado) {
        return dado.toString();
    }

    static void consultar(Dado dado) {};
    static void atualizar(Dado dado) {};
    static void excluir(Dado dado) {};
    static void editar(Dado dado) {};
}
