package Modelos;

public abstract class Dado {
    private int codigo;

    public Dado(int codigo) {
        this.codigo = codigo;
    }

    public Dado() {
        this.codigo = (int) ((Math.random() * 32) + 1);
    }

    public abstract Dado stringToDado(String dado);

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
}
