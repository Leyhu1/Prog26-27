package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Piloto extends Humanoide implements Calificable{

    private static int contadorPiloto = 0;
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private TipoNave tipoNave;
    private Rango rango;
    private int idPiloto;
    private String indicativo;
    private LocalDate fechaAlta;
    private int horasVuelo;
    private double punteria;
    private double maniobra;


    public Piloto(String nombre, LocalDate fechaNacimiento, String dei, String planetaOrigen,
                  TipoNave tipoNave, Rango rango, String indicativo, LocalDate fechaAlta, int horasVuelo, double punteria, double maniobra) {
        super(nombre, fechaNacimiento, dei, planetaOrigen);

        this.tipoNave = tipoNave;
        this.rango = rango;
        this.idPiloto = contadorPiloto++;
        this.indicativo = indicativo;
        this.fechaAlta = fechaAlta;
        this.horasVuelo = horasVuelo;
        this.punteria = punteria;
        this.maniobra = maniobra;
    }

    public TipoNave getTipoNave() {
        return tipoNave;
    }

    public Rango getRango() {
        return rango;
    }

    public int getIdPiloto() {
        return idPiloto;
    }

    public String getIndicativo() {
        return indicativo;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public int getHorasVuelo() {
        return horasVuelo;
    }

    public double getPunteria() {
        return punteria;
    }

    public double getManiobra() {
        return maniobra;
    }

    public void setRango(Rango rango) {
        this.rango = rango;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Tipo de Nave: ").append(this.tipoNave).append("\n");
        sb.append("Rango: ").append(this.rango).append("\n");
        sb.append("Id piloto: ").append(this.idPiloto).append("\n");
        sb.append("Indicativo: ").append(this.indicativo).append("\n");
        sb.append("Fecha Alta: ").append(this.fechaAlta.format(dtf)).append("\n");
        sb.append("Horas de vuelo: ").append(this.horasVuelo).append("\n");
        sb.append("Punteria: ").append(this.punteria).append("\n");
        sb.append("Maniobra: ").append(this.maniobra).append("\n");
        return sb.toString();
    }

    public String mostrarInfoPiloto() {
        return this.toString();
    }

    @Override
    public double calcularEficiencia() {
        return (punteria + maniobra) / 2 + Math.min(horasVuelo / 100.0,10);
    }
}
