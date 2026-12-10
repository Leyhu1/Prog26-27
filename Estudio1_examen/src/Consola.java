import java.time.LocalDate;

public class Consola extends Producto {


    private String marca;
    private String modelo;
    public double almacenamiento;
    private boolean portatil;

    public Consola(String nombre, String cod, double precio, LocalDate fechaRegistro, int stock,
                      String marca, String modelo, double almacenamiento) {
        super(nombre, cod, precio, fechaRegistro, stock);

        this.marca = marca;
        this.modelo = modelo;
        this.almacenamiento = almacenamiento;
        this.portatil = false;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double getAlmacenamiento() {
        return almacenamiento;
    }

    public boolean isPortatil() {
        return portatil;
    }

    public void setPortatil(boolean portatil) {
        this.portatil = portatil;
    }

    public String mostrarInfoConsola(){
        return this.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Marca: ").append(this.marca).append("\n");
        sb.append("Modelo: ").append(this.modelo).append("\n");
        sb.append("Almacenamiento: ").append(this.almacenamiento).append(" GB").append("\n");
        String s = this.portatil ? "SI" : "NO"; // Operador ternario
        sb.append("Portatil: ").append(s).append("\n");;
        return sb.toString();
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecio() * 1.05;
    }
}
