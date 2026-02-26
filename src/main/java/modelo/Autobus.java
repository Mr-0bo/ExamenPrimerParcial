package modelo;

public class Autobus implements Transporte {
    public double calcularCosto(double distancia) {
        // 12 pesos por km
        return distancia * 12.0;
    }

    public String getTipo() {
        return "Autobus";
    }
}