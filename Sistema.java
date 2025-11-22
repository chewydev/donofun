import java.util.*;
import java.io.*;

public class Sistema {

    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Fundacion> fundaciones = new ArrayList<>();
    private ArrayList<Donacion> donaciones = new ArrayList<>();
    private ArrayList<Mensaje> mensajes = new ArrayList<>();

    private Usuario usuarioActual = null;

    private Scanner sc = new Scanner(System.in);
    private String archivo;

    public Sistema(String archivo) {
        this.archivo = archivo;
        cargarDatos();
    }

    public void iniciar() {
        int opcion;

        do {
            limpiarPantalla();
            System.out.println("===== DONOFUN =====");
            System.out.println("1. Iniciar sesión");
            System.out.println("2. Registrarse");
            System.out.println("3. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> login();
                case 2 -> registrarse();
                case 3 -> {
                    guardarDatos();
                    System.out.println("Saliendo...");
                }
                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 3);
    }

    private void login() {
        limpiarPantalla();
        System.out.println("=== Iniciar sesión ===");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Contraseña: ");
        String pass = sc.nextLine();

        Usuario u = buscarUsuario(nombre);

        if (u != null && u.getPassword().equals(pass)) {
            usuarioActual = u;

            if (usuarioActual instanceof Administrador) {
                menuAdministrador();
            } else {
                menuUsuario();
            }
        } else {
            System.out.println("Credenciales incorrectas.");
        }
    }

    private void menuUsuario() {
        int opcion;

        do {
            limpiarPantalla();
            System.out.println("=== Menú de usuario (" + usuarioActual.getNombre() + ") ===");
            System.out.println("1. Listar fundaciones");
            System.out.println("2. Donar");
            System.out.println("3. Enviar mensaje");
            System.out.println("4. Ver mensajes");
            System.out.println("5. Cerrar sesión");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> listarFundaciones();
                case 2 -> realizarDonacion();
                case 3 -> enviarMensaje();
                case 4 -> verMensajes();
                case 5 -> usuarioActual = null;
                default -> System.out.println("Opción inválida.");
            }

            if (opcion != 4) {
                System.out.println("\nPresione ENTER para continuar...");
                sc.nextLine();
            }

        } while (usuarioActual != null);
    }

    private void menuAdministrador() {
        int opcion;

        do {
            limpiarPantalla();
            System.out.println("=== Menú Administrador (" + usuarioActual.getNombre() + ") ===");
            System.out.println("1. Listar usuarios");
            System.out.println("2. Listar donaciones");
            System.out.println("3. Listar mensajes");
            System.out.println("4. Cerrar sesión");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> listarUsuariosAdmin();
                case 2 -> listarDonacionesAdmin();
                case 3 -> listarMensajesAdmin();
                case 4 -> usuarioActual = null;
                default -> System.out.println("Opción inválida.");
            }

            if (opcion != 4) {
                System.out.println("\nPresione ENTER para continuar...");
                sc.nextLine();
            }

        } while (usuarioActual != null);
    }

    private void registrarse() {
        limpiarPantalla();
        System.out.println("=== Registro ===");
        System.out.println("1. Donante");
        System.out.println("2. Fundación");
        System.out.print("Opción: ");
        int op = sc.nextInt();
        sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        if (buscarUsuario(nombre) != null) {
            System.out.println("Ya existe un usuario con ese nombre.");
            return;
        }

        System.out.print("Contraseña: ");
        String pass = sc.nextLine();

        if (op == 1) {
            Donante d = new Donante(nombre, pass);
            usuarios.add(d);
            System.out.println("Donante registrado.");
        } else if (op == 2) {
            Fundacion f = new Fundacion(nombre, pass);
            usuarios.add(f);
            fundaciones.add(f);
            System.out.println("Fundación registrada.");
        }
    }

    private void listarUsuariosAdmin() {
        System.out.println("=== Usuarios registrados ===");
        for (Usuario u : usuarios) {
            String tipo = (u instanceof Fundacion) ? "Fundación" :
                        (u instanceof Donante) ? "Donante" : "Administrador";

            System.out.println("- " + u.getNombre() + " (" + tipo + ")");
        }
    }

    private void listarDonacionesAdmin() {
        System.out.println("=== Donaciones registradas ===");
        for (Donacion d : donaciones) {
            System.out.println(
                d.getDonante().getNombre() + " -> " +
                d.getFundacion().getNombre() + 
                " | " + d.getMonto() + 
                " | " + d.getCategoria()
            );
        }
    }

    private void listarMensajesAdmin() {
        System.out.println("=== Mensajes ===");
        for (Mensaje m : mensajes) {
            System.out.println(
                m.getEmisor().getNombre() +
                " -> " + m.getReceptor().getNombre() +
                " | " + m.getContenido()
            );
        }
    }

    private void listarFundaciones() {
        limpiarPantalla();
        System.out.println("=== Fundaciones ===");
        for (Fundacion f : fundaciones) {
            System.out.println("- " + f.getNombre());
        }
    }

    private void realizarDonacion() {
        if (!(usuarioActual instanceof Donante)) {
            System.out.println("Solo los donantes pueden donar.");
            return;
        }

        System.out.print("Fundación: ");
        String fundNom = sc.nextLine();
        Fundacion fund = buscarFundacion(fundNom);

        if (fund == null) {
            System.out.println("Fundación no encontrada.");
            return;
        }

        

        System.out.println("Categoría:");
        int i = 1;
        for (CategoriaDonacion c : CategoriaDonacion.values()) {
            System.out.println(i + ". " + c);
            i++;
        }
        
        System.out.print("Seleccione categoría: ");
        int catIndex = sc.nextInt();
        sc.nextLine();
        
        if (catIndex < 1 || catIndex > CategoriaDonacion.values().length) {
            System.out.println("Categoría inválida.");
            return;
        }
        
        CategoriaDonacion categoria = CategoriaDonacion.values()[catIndex - 1];
        
        System.out.print("Monto: ");
        double monto = sc.nextDouble();
        sc.nextLine();

        Donacion d = new Donacion((Donante) usuarioActual, fund, monto, categoria);
        donaciones.add(d);
        fund.recibirDonacion(d);

        System.out.println("Donación registrada.");
    }

    private void enviarMensaje() {
        System.out.print("Receptor: ");
        String nombre = sc.nextLine();
        Usuario receptor = buscarUsuario(nombre);

        if (receptor == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.print("Mensaje: ");
        String contenido = sc.nextLine();

        Mensaje m = new Mensaje(usuarioActual, receptor, contenido);
        mensajes.add(m);
        receptor.recibirMensaje(m);

        System.out.println("Mensaje enviado.");
    }

private void verMensajes() {
    limpiarPantalla();
    System.out.println("=== Tus mensajes ===");

    boolean tiene = false;

    for (Mensaje m : mensajes) {
        if (m.getReceptor().equals(usuarioActual) || m.getEmisor().equals(usuarioActual)) {
            tiene = true;

            String tipo = m.getReceptor().equals(usuarioActual)
                        ? "Recibido de"
                        : "Enviado a";

            String otro = m.getReceptor().equals(usuarioActual)
                        ? m.getEmisor().getNombre()
                        : m.getReceptor().getNombre();

            System.out.println(
                tipo + ": " + otro +
                " | Contenido: " + m.getContenido()
            );
        }
    }

    if (!tiene) {
        System.out.println("No tienes mensajes.");
    }

    System.out.println("\nPresione ENTER para continuar...");
    sc.nextLine();
}


    // -----------------------------------
    // Persistencia
    // -----------------------------------

private void cargarDatos() {
    File f = new File(archivo);
    if (!f.exists()) return;
    usuarios.clear();
    fundaciones.clear();
    mensajes.clear();
    donaciones.clear();
    try (BufferedReader br = new BufferedReader(new FileReader(f))) {

        String linea;
        String seccion = "";

        while ((linea = br.readLine()) != null) {

            if (linea.startsWith("[")) {
                seccion = linea;
                continue;
            }

            switch (seccion) {
                case "[USUARIOS]" -> cargarUsuario(linea);
                case "[DONACIONES]" -> cargarDonacion(linea);
                case "[MENSAJES]" -> cargarMensaje(linea);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

private void cargarUsuario(String linea) {
    if (linea.isBlank()) return;

    String[] partes = linea.split("\\|");
    String tipo = partes[0];
    String nombre = partes[1];
    String pass = partes[2];

    switch (tipo) {
        case "Donante" -> {
            Donante d = new Donante(nombre, pass);
            usuarios.add(d);
        }
        case "Administrador" -> {
            Administrador a = new Administrador(nombre, pass);
            usuarios.add(a);
        }
        case "Fundacion" -> {
            Fundacion f = new Fundacion(nombre, pass);
            usuarios.add(f);
            fundaciones.add(f);
        }
    }
}


private void cargarDonacion(String linea) {
    if (linea.isBlank()) return;

    String[] partes = linea.split("\\|");

    String donanteTxt = partes[0];
    String fundacionTxt = partes[1];
    String montoTxt = partes[2];
    String categoriaTxt = partes[3];

    Donante don = (Donante) buscarUsuario(donanteTxt);
    Fundacion fun = (Fundacion) buscarUsuario(fundacionTxt);

    CategoriaDonacion categoria = CategoriaDonacion.valueOf(categoriaTxt);

    double monto = montoTxt.equals("OTRO") ? Double.NaN : Double.parseDouble(montoTxt);

    Donacion d = new Donacion(don, fun, monto, categoria);

    donaciones.add(d);
}


private void cargarMensaje(String linea) {
    if (linea.isBlank()) return;

    String[] partes = linea.split("\\|");

    String[] actores = partes[0].split("->");
    String emisorTxt = actores[0];
    String receptorTxt = actores[1];
    String contenido = partes[1];

    Usuario emisor = buscarUsuario(emisorTxt);
    Usuario receptor = buscarUsuario(receptorTxt);

    mensajes.add(new Mensaje(emisor, receptor, contenido));
}



private void guardarDatos() {
    try (PrintWriter pw = new PrintWriter(new FileWriter(archivo))) {

        // ============================
        // GUARDAR USUARIOS
        // ============================
        pw.println("[USUARIOS]");
        for (Usuario u : usuarios) {
            String tipo;

            if (u instanceof Donante) tipo = "Donante";
            else if (u instanceof Administrador) tipo = "Administrador";
            else tipo = "Fundacion";

            pw.println(tipo + "|" + u.getNombre() + "|" + u.getPassword());
        }

        // ============================
        // GUARDAR DONACIONES
        // ============================
        pw.println("\n[DONACIONES]");
        for (Donacion d : donaciones) {

            String monto = Double.isNaN(d.getMonto())
                ? "OTRO"
                : String.valueOf(d.getMonto());

            pw.println(
                d.getDonante().getNombre() + "|" +
                d.getFundacion().getNombre() + "|" +
                monto + "|" +
                d.getCategoria()
            );
        }

        // ============================
        // GUARDAR MENSAJES
        // ============================
        pw.println("\n[MENSAJES]");
        for (Mensaje m : mensajes) {
            pw.println(
                m.getEmisor().getNombre() + "->" +
                m.getReceptor().getNombre() + "|" +
                m.getContenido()
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}


    // Utilidades
private Usuario buscarUsuario(String nombre) {
    for (Usuario u : usuarios) {
        if (u.getNombre().equals(nombre)) return u;
    }
    return null;
}

    private Fundacion buscarFundacion(String nombre) {
        for (Fundacion f : fundaciones) {
            if (f.getNombre().equalsIgnoreCase(nombre))
                return f;
        }
        return null;
    }

    private void limpiarPantalla() {
        for(int i = 0 ; i < 40 ; i++) System.out.println();
    }
}
