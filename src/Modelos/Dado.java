package Modelos;

public abstract class Dado {
    private int codigo;

    public abstract Dado stringToDado(String dado);

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
}
