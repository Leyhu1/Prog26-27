import java.time.LocalDate;

public class Videojuego extends Producto{

    private String plataforma;
    private Genero genero;
    public String pegi;
    private boolean multijugador;

    public Videojuego(String nombre, String cod, double precio, LocalDate fechaRegistro, int stock,
                      String plataforma, Genero genero, String pegi) {
        super(nombre, cod, precio, fechaRegistro, stock);

        this.plataforma = plataforma;
        this.genero = genero;
        this.pegi = pegi;
        this.multijugador = false;
    }

    public String getPlataforma() {
        return this.plataforma;
    }

    public Genero getGenero() {
        return this.genero;
    }

    public String getPegi() {
        return this.pegi;
    }

    public boolean isMultijugador() {
        return this.multijugador;
    }

    public void setMultijugador(boolean multijugador) {
        this.multijugador = multijugador;
    }

    public String mostrarInfoVideojuego(){
        return this.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Plataforma: ").append(this.plataforma).append("\n");
        sb.append("Genero: ").append(this.genero).append("\n");
        sb.append("Pegi: ").append(this.pegi).append("\n");
        String s = this.multijugador ? "SI" : "NO"; // Operador ternario
        sb.append("Tiene Multijugador: ").append(s).append("\n");;
        return sb.toString();
    }

    @Override
    public double calcularPrecioFinal() {
        if (getPrecio() > 60) {
            return getPrecio() * 0.90;
        } else {
            return getPrecio();
        }
    }
}
