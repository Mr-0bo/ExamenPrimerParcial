package logica;

public class SinDescuento implements Promocion {
    public double aplicarDescuento(double costoBase) {
        return costoBase; // no hay cambios en el costo al no haber descuento alguno
    }
}