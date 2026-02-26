package logica;

public class DescuentoPorcentual implements Promocion {
    private double porcentaje;

    public DescuentoPorcentual(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public double aplicarDescuento(double costoBase) {
        // se resta el costo base al porcentaje para obtener el total del pago.
        return costoBase - (costoBase * (porcentaje / 100));
    }
}