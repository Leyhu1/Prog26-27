import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cliente {

    private String dni;
    private String numSocio;
    private String nombre;
    private String direccion;
    private LocalDate fechaNacimiento;
    private LocalDate fechaBaja;

    private Producto [] productosComprados;

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    private static int contadorClientes = 0;
    private int numProductos;

    public Cliente(String dni, String nombre, String direccion, LocalDate fechaNacimiento) {
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;

        this.numSocio = String.format("S-%4d", ++contadorClientes);
        this.fechaBaja = null;
        this.productosComprados = new Producto[10];
    }

    public String getDni() {
        return dni;
    }

    public String getNumSocio() {
        return numSocio;
    }

    public String getNombre() {
        return nombre;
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

    public boolean tieneProductosComprados() {
        boolean tieneProductosComprados = false;
        if(this.numProductos > 0){
            for(int i = 0; i < this.numProductos; i++){
                if(this.productosComprados[i].isDisponible()){
                    tieneProductosComprados = true;
                    return tieneProductosComprados;
                }
            }
        }
        return tieneProductosComprados;
    }

    @Override
    public String toString() {
        StringBuilder infoCliente = new StringBuilder();
        infoCliente.append("DNI: " + this.dni + "\n");
        infoCliente.append("Numero de socio: " + this.numSocio + "\n");
        infoCliente.append("Nombre: " + this.nombre+ "\n");
        infoCliente.append("Direccion: " + this.direccion+ "\n");
        infoCliente.append("Fecha de registro: " + this.fechaNacimiento + "\n");
        infoCliente.append("Fecha de baja: " + (this.fechaBaja==null ? "Sin fecha" : this.fechaBaja ) + "\n");
        return infoCliente.toString();
    }

    public String mostrarInfoCliente() {
        return this.toString();
    }

    public String mostrarProductosComprados() {
        StringBuilder sb = new StringBuilder();
        if(this.numProductos > 0){
            for(int i = 0; i < this.numProductos; i++){
                sb.append(this.productosComprados[i].toString());
            }
        }else{
            sb.append("NO HAY Productos Comprados");
        }
        return sb.toString();
    }

    public void comprarProductos(Producto producto) {
        //Necesito comprobar el limite del array y en tal caso aumentar la dimension
        if(this.numProductos == this.productosComprados.length){
            this.aumentarProductos();
        }
        this.productosComprados[this.numProductos] = producto;
        this.numProductos++;
    }

    private void aumentarProductos(){
        Producto [] productAux = new Producto[this.productosComprados.length * 2];
        for(int i = 0; i < this.numProductos; i++){
            productAux[i] = this.productosComprados[i];
        }
        this.productosComprados = productAux;
    }
}
