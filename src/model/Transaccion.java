package model;

public class Transaccion {
    private String description;
    private double monto;
    private String tipo;

    public Transaccion(String description, double monto, String tipo){
        this.description = description;
        this.monto = monto;
        this.tipo = tipo;
    }
    public String getDescription() {
        return description;
    }
    public double getMonto() {
        return monto;
    }
    public String getTipo() {
        return tipo;
    }
    public void add(Transaccion transaccion) {
        // This method seems to be incorrectly named or used.
        // It should probably add the transaction to a list or perform some action.
        // However, as per the current context, it does not do anything meaningful.
        // You might want to implement this method properly based on your requirements.
        
    }
    
}
