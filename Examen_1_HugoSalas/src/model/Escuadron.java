package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Escuadron {

    private final int edadMinima = 18;
    private static int contadorEscuadron = 0;
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private String nombreEscuadron;
    private String codigo;
    private LocalDate fechaCreacion;

    private Comandante comandante;
    private int maxPilotos;
    private Piloto [] pilotos;

    public Escuadron(String nombreEscuadron, String codigo, LocalDate fechaCreacion, Comandante comandante, int maxPilotos) {
        this.nombreEscuadron = nombreEscuadron;
        this.codigo = String.format("ESC-%5d", ++contadorEscuadron);
        this.fechaCreacion = fechaCreacion;
        this.comandante = comandante;
        this.maxPilotos = maxPilotos;

        pilotos = new Piloto[maxPilotos];
    }

    public String getNombreEscuadron() {
        return nombreEscuadron;
    }

    public String getCodigo() {
        return codigo;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public Comandante getComandante() {
        return comandante;
    }

    public int getMaxPilotos() {
        return maxPilotos;
    }

    public void setNombreEscuadron(String nombreEscuadron) {
        this.nombreEscuadron = nombreEscuadron;
    }

    public void setComandante(Comandante comandante) {
        this.comandante = comandante;
    }

    public boolean asignarPiloto(Piloto p) {
        boolean registrado = false;
        StringBuilder esMenor = new StringBuilder();
        if(p != null){
            int index = this.buscarPilotoIndicativo(p);
            int edad = LocalDate.now().getYear() - p.fechaNacimiento.getYear();
            if(index != -1){
                if(edad < edadMinima){
                    esMenor.append("El piloto es menor de edad");

                }
                else if (edad >= edadMinima) {
                    pilotos[this.maxPilotos] = p;
                    p.nIdentificacion = String.format(p.dei + "-" + codigo + "-" + p.getIdPiloto());
                    this.maxPilotos++;
                    registrado = true;
                }
            }
        }
        return registrado;
    }

    public int buscarPilotoIndicativo(Piloto p){
        int index = -1;
        if(p != null) {
            for (int i = 0; i < this.maxPilotos; i++) {
                if (this.pilotos[i].getIndicativo().equalsIgnoreCase(p.getIndicativo())) {
                    index = i;
                    break;
                }
            }
        }
        return index;
    }

    public boolean eliminarPiloto(Piloto p, String DEI) {
        boolean eliminar = false;
        if (p != null) {
            int index = this.buscarPilotoIndicativo(p);
            if(index != -1) {
                    this.pilotos[index].nIdentificacion = null;
                    this.maxPilotos--;
                    eliminar = true;
                }
            }
        return eliminar;
    }


    public double calcularEficienciaMedia(){
        double media = pilotos[maxPilotos].calcularEficiencia() / maxPilotos;

        return media;
    }


    @Override
    public String toString() {
        StringBuilder infoEscuadron = new StringBuilder();
        infoEscuadron.append("Nombre: " + this.nombreEscuadron + "\n");
        infoEscuadron.append("Codigo: " + this.codigo + "\n");
        infoEscuadron.append("Comandante: " + this.comandante + "\n");
        infoEscuadron.append("Numero de Pilotos: " + this.maxPilotos + "\n");
        infoEscuadron.append("Fecha de Nacimiento: " + this.fechaCreacion.format(dtf) + "\n");
        return infoEscuadron.toString();
    }

    public String mostrarInfoEscuadron(){
        return this.toString();
    }

    public String mostrarPilotos(){
        StringBuilder sb = new StringBuilder();
        if(this.maxPilotos > 0 ){
            for(int i = 0; i < this.maxPilotos; i++){
                sb.append(this.pilotos[i].toString());
            }
        }else{
            sb.append("No hay pilotos en el escuadron");
        }
        return sb.toString();
    }


}
