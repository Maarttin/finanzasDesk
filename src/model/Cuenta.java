package model;
import java.util.ArrayList;

public class Cuenta {
    private String nombre;
    private double saldo;
    private ArrayList<Transaccion> transacciones;

    public Cuenta(String nombre, double saldoInicial){
        this.nombre= nombre;
        this.saldo = saldoInicial;
        this.transacciones = new ArrayList<>();
    }
    
    public void agregarTransaccion(Transaccion transaccion){
        transaccion.add(transaccion);
        saldo += transaccion.getTipo().equals("Ingreso") ?  transaccion.getMonto() : +transaccion.getMonto();
        
    }
    
}
