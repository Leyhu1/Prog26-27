import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Producto {

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    private static int contador = 0;

    protected String nombre;
    protected String cod;
    protected double precio;
    protected LocalDate fechaRegistro;
    protected LocalDate fechaBaja;
    protected int stock;
    protected boolean disponible;

    public Producto(String nombre, String cod, double precio, LocalDate fechaRegistro, int stock) {
        this.nombre = nombre;
        this.cod = String.format("P-%04d",++contador);
        this.precio = precio;
        this.fechaRegistro = fechaRegistro;
        this.stock = stock;

        this.fechaBaja = null;
        this.disponible = false;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCod() {
        return cod;
    }

    public double getPrecio() {
        return precio;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public int getStock() {
        return stock;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public abstract double calcularPrecioFinal();

    public String mostrarInfoProducto(){
        return this.toString();
    }

    @Override
    public String toString() {
        StringBuilder infoProducto = new StringBuilder();
        infoProducto.append("Nombre: " + this.nombre + "\n");
        infoProducto.append("Codigo: " + this.cod + "\n");
        infoProducto.append("Precio: " + this.precio + "\n");
        infoProducto.append("Fecha de registro: " + this.fechaRegistro + "\n");
        infoProducto.append("Disponible: " + (this.disponible ? "SI" : "NO" )+ "\n");
        infoProducto.append("Fecha de baja: " + (this.fechaBaja==null ? "Sin fecha" : this.fechaBaja ) + "\n");
        infoProducto.append("Numero de unidades: " + this.stock + "\n");
        return infoProducto.toString();
    }
}
