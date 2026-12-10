import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class VideoDaw {

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private String cif;
    private String direccion;
    private LocalDateTime fechaAlta;

    private Pelicula [] peliculasRegistradas;
    private Cliente[] clientesRegistrados;

    private int contadorClientes = 0;
    private int contadorPeliculas = 0;

    public VideoDaw(String cif, String direccion, LocalDateTime fechaAlta) {
        this.cif = cif;
        this.direccion = direccion;
        this.fechaAlta = fechaAlta;

        peliculasRegistradas = new Pelicula[100];
        clientesRegistrados = new Cliente[100];
    }

    public String getCif() {
        return cif;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDateTime getFechaAlta() {
        return fechaAlta;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public boolean alquilarPelicula(Pelicula pelicula, Cliente cliente){
        boolean alquilado = false;
        if (pelicula != null && cliente != null){
            int index = this.buscarPeliculaCodigo(pelicula);
            int indexCliente = this.buscarClienteDni(cliente);
            if (index != -1 && indexCliente != -1){
                if (!this.peliculasRegistradas[index].isAlquilada() && this.peliculasRegistradas[index].getFechaBaja() != null){
                    this.peliculasRegistradas[index].setAlquilada(true);
                    this.peliculasRegistradas[index].setFechaAlquiler(LocalDateTime.now());

                    this.clientesRegistrados[indexCliente].alquilarPelicula(this.peliculasRegistradas[index]);

                    alquilado = true;
                }
            }
        }
        return alquilado;
    }

    public boolean registrarPelicula(Pelicula pelicula){
        boolean registrado = false;
        if (pelicula != null){
            int index = this.buscarPeliculaCodigo(pelicula);

            if (index != -1){
                if (this.contadorPeliculas == this.peliculasRegistradas.length){
                    this.aunmentarPeliculas();
                }
                this.peliculasRegistradas[contadorPeliculas] = pelicula;
                this.contadorPeliculas++;
                registrado = true;
            }
        }
        return true;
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

    public int buscarPeliculaCodigo(Pelicula pelicula){
        int index = -1;
        if (pelicula != null) {
                for (int i = 0; i < this.contadorPeliculas; i++) {

                    if (this.peliculasRegistradas[i].getCodigo().equalsIgnoreCase(pelicula.getCodigo())) {
                        index = i;
                        break;
                    }
                }
        }
        return index;
    }

    public boolean devolverePelicula(Pelicula pelicula, Cliente cliente){
        boolean devolver = false;
        if (pelicula != null && cliente != null){
            int index = this.buscarPeliculaCodigo(pelicula);
            int indexCliente = this.buscarClienteDni(cliente);
            if (index != -1 && indexCliente != -1){
                if (this.peliculasRegistradas[index].isAlquilada() && this.peliculasRegistradas[index].getFechaBaja() != null){
                    long fechaAlquiler = this.peliculasRegistradas[index].getFechaAlquiler().toEpochSecond(ZoneOffset.UTC);
                    long fechaActual = LocalDateTime.now().toEpochSecond(ZoneOffset.UTC);
                    if (fechaActual - fechaAlquiler < 172800){
                        this.peliculasRegistradas[index].setAlquilada(false);
                        this.peliculasRegistradas[index].setFechaAlquiler(null);
                        devolver = true;
                    }
                }
            }
        }
        return devolver;
    }

    public boolean registrarCliente(Cliente cliente){
        boolean registrado = false;
        if (cliente != null){
            int index = -1;
            if (this.contadorClientes > 0) {
                for (int i = 0; i < this.contadorClientes; i++) {

                    if (this.clientesRegistrados[i].getDni().equalsIgnoreCase(cliente.getDni())){
                        index = i;
                        break;
                    }
                }
            }
            if (index == -1){
                //Comprobar tamaño del array o aumentar dimension
                if (this.contadorClientes == this.clientesRegistrados.length){
                    this.aunmentarClientes();
                }
                this.clientesRegistrados[contadorClientes] = cliente;
                this.contadorClientes++;
                registrado = true;
            }
        }

        return registrado;
    }

    public boolean bajaCliente(Cliente cliente){
        boolean estado = false;
        if (cliente != null){
            int index = this.buscarClienteDni(cliente);
            if (index != -1){
                if (this.clientesRegistrados[index].tienePeliculasAlquiladas() == false) {
                    this.clientesRegistrados[index].setFechaBaja(LocalDate.now());
                    estado = true;
                }
            }
        }
        return estado;
    }

    public boolean bajaPelicula(Pelicula pelicula){
        boolean estado = false;
        if (pelicula != null){
            int index = this.buscarPeliculaCodigo(pelicula);
            if (index != -1){
                if (this.peliculasRegistradas[index].isAlquilada() == false) {
                    this.peliculasRegistradas[index].setFechaBaja(LocalTime.now());
                    estado = true;
                }
            }
        }
        return estado;
    }

    public String mostrarInfoVideoDaw(){
        return this.toString();
    }


    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("cif= ").append(cif).append("\n");
        sb.append("direccion= ").append(direccion).append("\n");
        sb.append("fechaAlta= ").append(fechaAlta).append("\n");
        return sb.toString();
    }

    public String mostrarPeliculas(){
        StringBuilder sb = new StringBuilder();
        if (this.contadorPeliculas > 0){
            for (int i = 0; i < this.contadorPeliculas; i++){
                sb.append(this.peliculasRegistradas[i].toString());
            }
        }
        else {
            sb.append("No hay peliculas registradas");
        }
        return sb.toString();
    }
    public String mostrarClientes(){
        StringBuilder sb = new StringBuilder();
        if (this.contadorClientes > 0){
            for (int i = 0; i < this.contadorClientes; i++){
                sb.append(this.clientesRegistrados[i].toString());
            }
        }
        else {
            sb.append("No hay Clientes registradas");
        }
        return sb.toString();
    }

    private void aunmentarPeliculas(){
        Pelicula [] pelisAux = new Pelicula[this.peliculasRegistradas.length * 2];
        for (int i = 0; i < this.contadorPeliculas; i++){
            pelisAux[i] = this.peliculasRegistradas[i];
        }
        this.peliculasRegistradas = pelisAux;
    }

    private void aunmentarClientes(){
        Cliente [] clienteAux = new Cliente[this.clientesRegistrados.length * 2];
        for (int i = 0; i < this.contadorClientes; i++){
            clienteAux[i] = this.clientesRegistrados[i];
        }
        this.clientesRegistrados = clienteAux;
    }
}
