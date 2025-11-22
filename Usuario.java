import java.util.ArrayList;

public abstract class Usuario {

    protected String nombre;
    protected String password;
    protected ArrayList<Mensaje> mensajes = new ArrayList<>();

    public Usuario(String nombre, String password) {
        this.nombre = nombre;
        this.password = password;
    }

    public String getNombre() { return nombre; }
    public String getPassword() { return password; }

    public void recibirMensaje(Mensaje m) {
        mensajes.add(m);
        System.out.println("Nuevo mensaje para " + nombre);
    }
}
