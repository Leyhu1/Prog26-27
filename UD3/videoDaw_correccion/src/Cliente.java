import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cliente {

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    private static int contadorSocios = 0;
    private int numPeliculasAlquiladas;

    private String nombre;
    private String dni;
    private String numSocio;
    private String direccion;
    private LocalDate fechaNacimiento;
    private LocalDate fechaBaja;
    private Pelicula [] peliculasAlquiladas;

    public Cliente(String nombre, String dni, String direccion, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.dni = dni;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;

        this.numSocio = String.format("S-%4d", ++contadorSocios);
        this.fechaBaja = null;
        this.peliculasAlquiladas = new Pelicula[10];
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public String getNumSocio() {
        return numSocio;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public boolean tienePeliculasAlquiladas(){
        boolean tienePeliculasAlquiladas = false;
        if (this.numPeliculasAlquiladas > 0){
            for (int i = 0; i < this.numPeliculasAlquiladas; i++){
                if (this.peliculasAlquiladas[i].isAlquilada()){
                    tienePeliculasAlquiladas = true;
                    return tienePeliculasAlquiladas;
                }
            }
        }
        return tienePeliculasAlquiladas;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("nombre= ").append(nombre).append("\n");
        sb.append("dni= ").append(dni).append("\n");
        sb.append("numSocio= ").append(numSocio).append("\n");
        sb.append("direccion= ").append(direccion).append("\n");
        sb.append("fechaNacimiento= ").append(fechaNacimiento).append("\n");
        sb.append("fechaBaja= ").append((this.fechaBaja == null ? "Sin fecha" : this.fechaBaja.format(dtf)) +"\n");

        return sb.toString();
    }

    public String mostrarInfoCliente(){
        return this.toString();
    }

    public String mostrarPeliculasAlquiladas(){
        StringBuilder sb = new StringBuilder();
        if (this.numPeliculasAlquiladas > 0){
            for (int i = 0; i < this.numPeliculasAlquiladas; i++){
                sb.append(this.peliculasAlquiladas[i].toString());
            }
        } else {
            sb.append("No hay peliculas alquiladas");
        }
        return sb.toString();
    }

    public void alquilarPelicula(Pelicula pelicula) {
        //necesito comprobar el limite del array y en tal caso aunmentar la dimension
        if (this.numPeliculasAlquiladas == this.peliculasAlquiladas.length){
            this.aunmentarPeliculas();
        }
        this.peliculasAlquiladas[this.numPeliculasAlquiladas] = pelicula;
        this.numPeliculasAlquiladas++;
    }

    private void aunmentarPeliculas(){
        Pelicula [] pelisAux = new Pelicula[this.peliculasAlquiladas.length * 2];
        for (int i = 0; i < this.numPeliculasAlquiladas; i++){
            pelisAux[i] = this.peliculasAlquiladas[i];
        }
        this.peliculasAlquiladas = pelisAux;
    }
}
