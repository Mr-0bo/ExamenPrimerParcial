package modelo;

public class Taxi implements Transporte {
    public double calcularCosto(double distancia) {
        // tiene banderazo (tarifa inicial) y luego el costo por km
        double banderazo = 20.0;
        return banderazo + (distancia * 15.0);
    }

    public String getTipo() {
        return "Taxi";
    }
}