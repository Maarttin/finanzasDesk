package model;


public class Meta {
    private String objetivo;
    private double montoObjetivo;
    private double montoActual;

    public Meta(String objetivo, double montoObjetivo) {
        this.objetivo = objetivo;
        this.montoObjetivo = montoObjetivo;
        this.montoActual = 0.0;
    }

    public void aportar(double cantidad){
        montoActual += cantidad;
    }

    public boolean alcanzada(){
        return montoActual >= montoObjetivo;
    
    }

    
}
