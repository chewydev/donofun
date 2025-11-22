import java.util.ArrayList;

public class Fundacion extends Usuario {

    private ArrayList<Donacion> donacionesRecibidas = new ArrayList<>();

    public Fundacion(String nombre, String password) {
        super(nombre, password);
    }

    public void recibirDonacion(Donacion d) {
        donacionesRecibidas.add(d);
        System.out.println("La fundación " + nombre + " recibió una donación.");
    }
}
