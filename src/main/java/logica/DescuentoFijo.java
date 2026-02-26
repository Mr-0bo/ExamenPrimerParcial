package logica;

public class DescuentoFijo implements Promocion {
    private double montoFijo;

    public DescuentoFijo(double montoFijo) {
        this.montoFijo = montoFijo;
    }

    public double aplicarDescuento(double costoBase) {
        // se resta el costo base al monto fijo para obtener el total del pago
        double total = costoBase - montoFijo;
        if (total < 0) {
            total = 0; // para no terminar debiendole al cliente en caso de que el monto fijo sea mayor al costo base del viaje que han solicitado
        }
        return total;
    }
}