package Excecoes;

public class CodigoDesconhecidoException extends RuntimeException {
    public CodigoDesconhecidoException(String message) {
        super(message);
    }
}
