package Excecoes;

import java.io.IOException;

public class CaminhoIncorretoException extends IOException {
    public CaminhoIncorretoException(String message) {
        super(message);
    }
}
