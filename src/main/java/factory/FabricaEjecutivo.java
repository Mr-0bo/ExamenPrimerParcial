package factory;

import modelo.TransporteEjecutivo;
import modelo.Transporte;

public class FabricaEjecutivo implements TransporteFactory {
    public Transporte crearTransporte() {
        return new TransporteEjecutivo();
    }
}