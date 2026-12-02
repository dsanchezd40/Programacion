package e21t5;

public class CuentaClave extends Cuenta {

    private String clave;

    public CuentaClave() {
        super();
        this.clave = "";
    }

    public CuentaClave(String clave) {
        super();
        this.clave = clave;
    }

    public CuentaClave(float saldo, String clave) {
        super(saldo);
        this.clave = clave;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    // Sólo permite la extracción si hay saldo suficiente; si no, no hace nada
    @Override
    public void extraer(float c) {
        if (c <= getSaldo()) {
            super.extraer(c);
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", Clave: " + clave;
    }
}
