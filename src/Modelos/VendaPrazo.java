package Modelos;

import java.time.LocalDate;

public class VendaPrazo extends Venda {
    public VendaPrazo(String dataVencimento, int codigoCliente) {
        super(LocalDate.now(), LocalDate.parse(dataVencimento, formato), "Prazo", codigoCliente);
    }

}
