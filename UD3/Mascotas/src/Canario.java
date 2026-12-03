import java.time.LocalDate;

public class Canario extends Aves{

    private String color;
    private boolean canta;

    public Canario(String nombre, String estado, LocalDate fechaNacimiento, String pico, boolean vuela,
                   String color, boolean canta) {
        super(nombre, estado, fechaNacimiento, pico, vuela);
        this.color = color;
        this.canta = canta;
    }

    public String getColor() {
        return this.color;
    }

    public boolean isCanta() {
        return this.canta;
    }

    public void setCanta(boolean canta) {
        this.canta = canta;
    }

    @Override
    public String volar() {
        return this.vuela ? "SI" : "NO";
    }

    @Override
    public String hablar() {
        return "Pio";
    }

    @Override
    protected String muestra() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb.append("Pico: ").append(this.pico).append("\n");
        sb.append("Vuela: ");

        String puedeVolar = this.vuela  ? "SI" : "NO";

        sb.append(puedeVolar).append("\n");
        sb.append("Color: ").append(this.color).append("\n");
        sb.append("Canta: ");

        String puedeCantar = this.canta  ? "SI" : "NO";

        sb.append(puedeCantar).append("\n");
        return sb.toString();
    }
}
