package modelo;

public class TransporteEjecutivo implements Transporte {
    public double calcularCosto(double distancia) {
        // tarifa base alta y el km sale mas caro en comparación con otros transportes.
        double tarifaBase = 100.0;
        return tarifaBase + (distancia * 35.0);
    }

    public String getTipo() {
        return "Transporte Ejecutivo";
    }
}