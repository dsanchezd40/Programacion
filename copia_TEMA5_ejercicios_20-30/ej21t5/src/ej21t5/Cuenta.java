package ej21t5;

public class Cuenta {

    private float saldo;

    public Cuenta() {
        this.saldo = 0;
    }

    public Cuenta(float saldo) {
        this.saldo = saldo;
    }

    // Agrega al saldo de la cuenta la cantidad recibida
    public void ingresar(float c) {
        this.saldo = this.saldo + c;
    }

    // Descuenta del saldo la cantidad recibida (el saldo puede quedar en negativo)
    public void extraer(float c) {
        this.saldo = this.saldo - c;
    }

    public float getSaldo() {
        return saldo;
    }
}
