package model;

import java.time.LocalDate;

public class Comandante extends Piloto{

    private String codComandante;
    private double estrategia;
    private double liderazgo;

    public Comandante(String nombre, LocalDate fechaNacimiento, String dei, String planetaOrigen,
                      TipoNave tipoNave, Rango rango, String indicativo, LocalDate fechaAlta, int horasVuelo, double punteria, double maniobra,
                      double estrategia, double liderazgo) {
        super(nombre, fechaNacimiento, dei, planetaOrigen,
                tipoNave, rango, indicativo, fechaAlta, horasVuelo, punteria, maniobra);

        this.codComandante = String.format("CMD-%4d", Math.random());
        this.estrategia = estrategia;
        this.liderazgo = liderazgo;
    }

    public String getCodComandante() {
        return codComandante;
    }

    public double getEstrategia() {
        return estrategia;
    }

    public double getLiderazgo() {
        return liderazgo;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Codigo Comandante: ").append(this.codComandante).append("\n");
        sb.append("Estrategia: ").append(this.estrategia).append("\n");
        sb.append("Liderazgo: ").append(this.liderazgo).append("\n");
        return sb.toString();
    }

    public String mostrarInfoComandante() {
        return this.toString();
    }

    @Override
    public double calcularEficiencia() {
        return (super.calcularEficiencia()) + (estrategia + liderazgo) / 2;
    }
}
