package Modelos;

import java.time.LocalDate;

public class VendaVista extends Venda {
    public VendaVista() {
        super(LocalDate.now(), LocalDate.now(), "Vista", -1);
    }
}
