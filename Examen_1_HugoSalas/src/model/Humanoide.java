package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Humanoide {

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    protected String nombre;
    protected LocalDate fechaNacimiento;
    protected String dei;
    protected String planetaOrigen;
    protected String nIdentificacion;

    public Humanoide(String nombre, LocalDate fechaNacimiento, String dei, String planetaOrigen) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.dei = dei;
        this.planetaOrigen = planetaOrigen;
        this.nIdentificacion = null;

    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getDei() {
        return dei;
    }

    public String getPlanetaOrigen() {
        return planetaOrigen;
    }

    public String getnIdentificacion() {
        return nIdentificacion;
    }


    @Override
    public String toString() {
        StringBuilder infoHumanoide = new StringBuilder();
        infoHumanoide.append("Nombre: " + this.nombre + "\n");
        infoHumanoide.append("DEI: " + this.dei + "\n");
        infoHumanoide.append("Planeta Origen: " + this.planetaOrigen + "\n");
        infoHumanoide.append("Fecha de Nacimiento: " + this.fechaNacimiento.format(dtf) + "\n");
        infoHumanoide.append("Numero de Identificacion: " + this.nIdentificacion + "\n");
        return infoHumanoide.toString();
    }

    public String mostrarInfoHumanoide() {
        return this.toString();
    }

    public int calcularEdad() {
        int edad = LocalDate.now().getYear() - fechaNacimiento.getYear();
        return edad;
    }
}
