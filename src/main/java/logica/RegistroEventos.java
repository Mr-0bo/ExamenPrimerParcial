package logica;

public class RegistroEventos {
    private static RegistroEventos instancia;

    private RegistroEventos() {
    }

    public static RegistroEventos getInstancia() {
        if(instancia == null) {
            instancia = new RegistroEventos();
        }
        return instancia;
    }

    public void registrar(String evento) {
        System.out.println(evento);
    }
}