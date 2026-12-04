package e32t5;

public class Numero {

    private int valor;

    public Numero() {
        this.valor = 0;
    }

    public Numero(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Valor: " + valor;
    }
}
