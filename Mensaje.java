public class Mensaje {

    private Usuario emisor;
    private Usuario receptor;
    private String contenido;

    public Mensaje(Usuario emisor, Usuario receptor, String contenido) {
        this.emisor = emisor;
        this.receptor = receptor;
        this.contenido = contenido;
    }

    public Usuario getEmisor() { return emisor; }
    public Usuario getReceptor() { return receptor; }
    public String getContenido() { return contenido; }
}
