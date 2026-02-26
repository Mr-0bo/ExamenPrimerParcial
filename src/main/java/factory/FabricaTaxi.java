package factory;

import modelo.Taxi;
import modelo.Transporte;

public class FabricaTaxi implements TransporteFactory {
    public Transporte crearTransporte() {
        return new Taxi();
    }
}