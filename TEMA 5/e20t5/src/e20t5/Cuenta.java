package e20t5;

public class Cuenta {

    private float saldo;

    public Cuenta() {
        this.saldo = 0;
    }

    public Cuenta(float saldo) {
        this.saldo = saldo;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    // Agrega al saldo la cantidad recibida
    public void ingresar(float c) {
        saldo = saldo + c;
    }

    // Descuenta del saldo la cantidad recibida (puede quedar en negativo)
    public void extraer(float c) {
        saldo = saldo - c;
    }

    @Override
    public String toString() {
        return "Saldo: " + saldo;
    }
}
