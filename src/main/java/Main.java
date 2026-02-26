import logica.*;
import modelo.*;
import factory.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("Prueba 1: ");
        TransporteFactory fabricaBus = new FabricaAutobus();
        Transporte t1 = fabricaBus.crearTransporte();
        Promocion p1 = new DescuentoPorcentual(10); // 10% de descuento
        Reserva r1 = new Reserva(t1, p1, 50.0); // viaje de 50 km

        double total1 = r1.procesarViaje();
        System.out.println("TOTAL A PAGAR RESERVA 1: $" + total1 + "\n");


        System.out.println("Prueba 2: ");
        TransporteFactory fabricaEjecutivo = new FabricaEjecutivo();
        Transporte t2 = fabricaEjecutivo.crearTransporte();
        Promocion p2 = new DescuentoFijo(100); // 100 pesos de descuento
        Reserva r2 = new Reserva(t2, p2, 15.5); // viaje de 15.5 km

        double total2 = r2.procesarViaje();
        System.out.println("TOTAL A PAGAR RESERVA 2: $" + total2 + "\n");


        System.out.println("Prueba de cambio dinamico: ");
        r2.cambiarPromocion(new SinDescuento());
        double totalSinPromo = r2.procesarViaje();
        System.out.println("TOTAL A PAGAR RESERVA 2 SIN PROMO: $" + totalSinPromo);
    }
}