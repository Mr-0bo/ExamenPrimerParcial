package factory;

import modelo.Autobus;
import modelo.Transporte;

public class FabricaAutobus implements TransporteFactory {
    public Transporte crearTransporte() {
        return new Autobus();
    }
}