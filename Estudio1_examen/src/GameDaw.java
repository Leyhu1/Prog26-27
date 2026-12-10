import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class GameDaw {

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private String cif;
    private String direccion;
    private LocalDate fechaAlta;

    private Producto [] productosRegistrados;
    private Cliente [] clientesRegistrados;

    private int contadorClientes = 0;
    private int contadorProductos = 0;

    public GameDaw(String cif, String direccion) {
        this.cif = cif;
        this.direccion = direccion;
        this.fechaAlta = LocalDate.now();

        productosRegistrados = new Producto[100];
        clientesRegistrados = new Cliente[100];
    }

    public String getCif() {
        return cif;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String mostrarInfoGameDaw() {
        return this.toString();
    }

    public boolean registrarProducto(Producto producto) {
        boolean registrado = false;
        if(producto != null){
            int index = this.buscarProductoCodigo(producto);

            if(index != -1){
                if(this.contadorProductos == this.productosRegistrados.length){
                    this.aumentarProductos();
                }
                productosRegistrados[this.contadorProductos] = producto;
                this.contadorProductos++;
            }
        }

        return registrado;
    }

    public int buscarProductoCodigo(Producto producto){
        int index = -1;
        if(producto != null) {
            for (int i = 0; i < this.contadorProductos; i++) {
                if (this.productosRegistrados[i].getCod().equalsIgnoreCase(producto.getCod())) {
                    index = i;
                    break;
                }
            }
        }
        return index;
    }

    public boolean registrarCliente(Cliente cliente) {
        boolean registrado = false;
        if(cliente != null) {
            int index = buscarClienteDni(cliente);
            if(index == -1) {
                //Comprobar tamaña del array o aumentar dimension
                if(this.contadorClientes == this.clientesRegistrados.length) {
                    this.aumentarClientes();
                }
                this.clientesRegistrados[this.contadorClientes] = cliente;
                this.contadorClientes++;
                registrado = true;
            }
        }
        return registrado;
    }

    private int buscarClienteDni(Cliente cliente) {
        int index = -1;
        if( this.contadorClientes > 0 ) {
            for (int i = 0; i < this.contadorClientes; i++) {
                if(this.clientesRegistrados[i].getDni().equalsIgnoreCase(cliente.getDni())) {
                    index = i;
                    break;
                }
            }
        }
        return index;
    }

    public boolean comprarProducto(Producto producto, Cliente cliente){
        boolean comprado = false;
        if (producto != null && cliente != null){
            int index = this.buscarProductoCodigo(producto);
            int indexCliente = this.buscarClienteDni(cliente);
            if (index != -1 && indexCliente != -1){
                if (!this.productosRegistrados[index].isDisponible() && this.clientesRegistrados[indexCliente].getFechaBaja() != null){
                    this.productosRegistrados[index].setDisponible(true);
                    this.productosRegistrados[index].setStock(contadorProductos--);
                    this.clientesRegistrados[indexCliente].comprarProductos(this.productosRegistrados[index]);
                    comprado = true;
                }
            }
        }

        return comprado;
    }

    public boolean devolverProducto(Producto producto, Cliente cliente){
        boolean devolver = false;
        if (producto != null && cliente != null){
            int index = this.buscarProductoCodigo(producto);
            int indexCliente = this.buscarClienteDni(cliente);
            if (index != -1 && indexCliente != -1){
                if (this.productosRegistrados[index].isDisponible() && this.clientesRegistrados[indexCliente].getFechaBaja() != null){
                    this.productosRegistrados[index].setDisponible(false);
                    this.productosRegistrados[index].setStock(contadorProductos++);
                    devolver = true;
                }
            }
        }
        return devolver;
    }

    public boolean bajaCliente(Cliente cliente){
        boolean estado = false;
        if (cliente != null){
            int index = this.buscarClienteDni(cliente);
            if (index != -1){
                if (!this.clientesRegistrados[index].tieneProductosComprados()){
                    this.clientesRegistrados[index].setFechaBaja(LocalDate.now());
                    return true;
                }
            }
        }
        return estado;
    }

    public boolean bajaProducto(Producto producto){
        boolean estado = false;
        if (producto != null){
            int index = this.buscarProductoCodigo(producto);
            if (index != -1){
                if (!this.productosRegistrados[index].isDisponible()){
                    if (this.productosRegistrados[index].getFechaBaja() != null) {
                        this.productosRegistrados[index].setFechaBaja(LocalDate.now());
                        return true;
                    }
                }
            }
        }
        return estado;
    }

    @Override
    public String toString() {
        StringBuilder infoGameDaw = new StringBuilder();
        infoGameDaw.append("CIF: " + this.cif + "\n");
        infoGameDaw.append("Direccion: " + this.direccion+ "\n");
        infoGameDaw.append("Fecha de registro: " + this.fechaAlta + "\n");
        return infoGameDaw.toString();
    }

    public String mostrarProductos(){
        StringBuilder sb = new StringBuilder();
        if(this.contadorProductos > 0 ){
            for(int i = 0; i < this.contadorProductos; i++){
                sb.append(this.productosRegistrados[i].toString());
            }
        }else{
            sb.append("NO HAY Productos REGISTRADAS");
        }
        return sb.toString();
    }

    public String mostrarClientes(){
        StringBuilder sb = new StringBuilder();
        if(this.contadorClientes > 0 ){
            for(int i = 0; i < this.contadorClientes; i++){
                sb.append(this.clientesRegistrados[i].toString());
            }
        }else{
            sb.append("NO HAY CLIENTES REGISTRADOS");
        }
        return sb.toString();
    }

    private void aumentarProductos(){
        Producto [] productAux = new Producto[this.productosRegistrados.length * 2];
        for(int i = 0; i < this.contadorProductos; i++){
            productAux[i] = this.productosRegistrados[i];
        }
        this.productosRegistrados = productAux;
    }

    private void aumentarClientes(){
        Cliente [] clientesAux = new Cliente[this.clientesRegistrados.length * 2];
        for(int i = 0; i < this.contadorClientes; i++){
            clientesAux[i] = this.clientesRegistrados[i];
        }
        this.clientesRegistrados = clientesAux;
    }

}
