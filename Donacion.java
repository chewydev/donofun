public class Donacion {

    private Donante donante;
    private Fundacion fundacion;
    private double monto;
    private CategoriaDonacion categoria;

    public Donacion(Donante donante, Fundacion fundacion, double monto, CategoriaDonacion categoria) {
    this.donante = donante;
    this.fundacion = fundacion;
    this.monto = monto; // <--- ARREGLADO
    this.categoria = categoria;
}

    public Donante getDonante() { return donante; }
    public Fundacion getFundacion() { return fundacion; }
    public double getMonto() { return monto; }
    public CategoriaDonacion getCategoria() { return categoria; }
}
