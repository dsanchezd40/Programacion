package e18t5;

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
    
    //TO STRING
    @Override
    public String toString(){
       return "Nombre: " + this.valor; 
    }
}
