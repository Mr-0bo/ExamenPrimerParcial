package modelo;

import logica.Promocion;
import logica.RegistroEventos;

public class Reserva {
    private Transporte transporte;
    private Promocion promocion;
    private double distancia;
    private RegistroEventos logger;

    public Reserva(Transporte transporte, Promocion promocion, double distancia) {
        this.transporte = transporte;
        this.promocion = promocion;
        this.distancia = distancia;
        this.logger = RegistroEventos.getInstancia();

        logger.registrar("Creación de reserva. Transporte seleccionado: " + transporte.getTipo());
    }

    // esto sirve para poder cambiar la promo si el cliente mete un codigo a mitad del proceso
    public void cambiarPromocion(Promocion nuevaPromocion) {
        this.promocion = nuevaPromocion;
    }

    public double procesarViaje() {
        double costoBase = transporte.calcularCosto(distancia);
        logger.registrar("Calculo del costo base completado: $" + costoBase);

        double costoFinal = promocion.aplicarDescuento(costoBase);
        logger.registrar("Aplicación de promoción. Costo actualizado a: $" + costoFinal);

        logger.registrar("Confirmación del viaje exitosa. Distancia: " + distancia + "km");
        return costoFinal;
    }
}