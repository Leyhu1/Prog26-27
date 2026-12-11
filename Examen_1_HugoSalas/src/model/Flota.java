package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Flota {

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private String nombre;
    private String codigo;
    private LocalDate fechaCreacion;
    private Comandante almirante;
    private int maxEscuadrones;
    private Escuadron [] escuadrones;
    private Piloto [] reserva;

    public Flota(String nombre, String codigo, LocalDate fechaCreacion, Comandante almirante, int maxEscuadrones) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.fechaCreacion = fechaCreacion;
        this.almirante = almirante;
        this.maxEscuadrones = maxEscuadrones;

        this.escuadrones = new Escuadron[maxEscuadrones];
        this.reserva = new Piloto[10];
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public Comandante getAlmirante() {
        return almirante;
    }

    public int getMaxEscuadrones() {
        return maxEscuadrones;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setAlmirante(Comandante almirante) {
        this.almirante = almirante;
    }

    public boolean registrarEscuadron(Escuadron e) {
        boolean registrado = false;
        if(e != null){
            int index = this.buscarEscuadronCodigo(e);
            if(index != -1){
                    escuadrones[this.maxEscuadrones] = e;
                    this.maxEscuadrones++;
                    registrado = true;
            }
        }
        return registrado;
    }

    public int buscarEscuadronCodigo(Escuadron e){
        int index = -1;
        if(e != null) {
            for (int i = 0; i < this.maxEscuadrones; i++) {
                if (this.escuadrones[i].getCodigo().equalsIgnoreCase(e.getCodigo())) {
                    index = i;
                    break;
                }
            }
        }
        return index;
    }



    public String mostrarEstadisticas(Escuadron e){
        StringBuilder estadisticas = new StringBuilder();
        if (e != null){
            int index = this.buscarEscuadronCodigo(e);
            if(index != -1){
                estadisticas.append(e.calcularEficienciaMedia());
            }
        }
        return estadisticas.toString();
    }


    @Override
    public String toString() {
        StringBuilder infoFlota = new StringBuilder();
        infoFlota.append("Nombre: " + this.nombre + "\n");
        infoFlota.append("Codigo: " + this.codigo + "\n");
        infoFlota.append("Almirante: " + this.almirante + "\n");
        infoFlota.append("Numero de Escuadrones: " + this.maxEscuadrones + "\n");
        infoFlota.append("Fecha de Creacion: " + this.fechaCreacion.format(dtf) + "\n");
        return infoFlota.toString();
    }

    public String mostrarInfoFlota(){
        return this.toString();
    }
}
