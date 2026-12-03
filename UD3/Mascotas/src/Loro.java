import java.time.LocalDate;

public class Loro extends Aves{

    private String origen;
    private boolean habla;

    public Loro(String nombre, String estado, LocalDate fechaNacimiento, String pico, boolean vuela,
                String origen, boolean habla) {
        super(nombre, estado, fechaNacimiento, pico, vuela);
        this.origen = origen;
        this.habla = habla;
    }

    public String getOrigen() {
        return this.origen;
    }

    public boolean isHabla() {
        return this.habla;
    }

    public void setHabla(boolean habla) {
        this.habla = habla;
    }

    @Override
    public String volar() {
        return this.vuela ? "SI" : "NO";
    }

    @Override
    public String hablar() {
        return this.habla ? "Hola!!" : "Grr";
    }

    @Override
    protected String muestra() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb.append("Pico: ").append(this.pico).append("\n");
        sb.append("Vuela: ");

        String puedeVolar = this.vuela  ? "SI" : "NO";

        sb.append(puedeVolar).append("\n");
        sb.append("Origen: ").append(this.origen).append("\n");
        sb.append("Habla: ");

        String puedeHablar = this.habla  ? "SI" : "NO";

        sb.append(puedeHablar).append("\n");
        return sb.toString();
    }

    public String saludar(){
        return this.habla ? "Hola" : "Grr";
    }
}
