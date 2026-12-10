//no es correcto, pero puede servir para el examen
import java.util.Scanner;
import java.time.LocalDate;

public class GestionGameDaw {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;
        GameDaw tienda = null;

        do {

            System.out.println("\n========== GAME DAW ==========");
            System.out.println("1. Crear y registrar tienda");
            System.out.println("2. Registrar videojuego");
            System.out.println("3. Registrar consola");
            System.out.println("4. Registrar cliente");
            System.out.println("5. Realizar compra");
            System.out.println("6. Devolver producto");
            System.out.println("7. Mostrar productos");
            System.out.println("8. Mostrar clientes");
            System.out.println("9. Dar de baja cliente");
            System.out.println("10. Dar de baja producto");
            System.out.println("11. Salir");
            System.out.println("==============================");

            System.out.print("Elige una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {

                case 1:
                    // CREAR TIENDA

                    if (tienda == null) {

                        System.out.print("Introduce el CIF: ");
                        String cif = sc.nextLine();

                        System.out.print("Introduce la dirección: ");
                        String direccion = sc.nextLine();

                        tienda = new GameDaw(
                                cif, direccion, LocalDate.now()
                        );

                        System.out.println("Tienda creada correctamente.");

                    } else {
                        System.out.println("Ya existe una tienda.");
                    }

                    break;

                case 2:
                    // REGISTRAR VIDEOJUEGO

                    if (tienda == null) {
                        System.out.println("Primero debes crear la tienda.");
                        break;
                    }

                    System.out.print("Código: ");
                    String codV = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombreV = sc.nextLine();

                    System.out.print("Precio: ");
                    double precioV = Double.parseDouble(sc.nextLine());

                    System.out.print("Stock: ");
                    int stockV = Integer.parseInt(sc.nextLine());

                    System.out.print("Plataforma: ");
                    String plataforma = sc.nextLine();

                    System.out.println("Géneros disponibles:");
                    for (Videojuego.Genero g : Videojuego.Genero.values()) {
                        System.out.println(g);
                    }

                    System.out.print("Género: ");
                    Videojuego.Genero genero =
                            Videojuego.Genero.valueOf(sc.nextLine().toUpperCase());

                    System.out.print("Clasificación por edad: ");
                    int edad = Integer.parseInt(sc.nextLine());

                    System.out.print("¿Es multijugador? (true/false): ");
                    boolean multi = Boolean.parseBoolean(sc.nextLine());

                    Videojuego videojuego = new Videojuego(
                            codV, nombreV, precioV, LocalDate.now(),
                            stockV, plataforma, genero, edad, multi
                    );

                    tienda.registrarProducto(videojuego);

                    break;

                case 3:
                    // REGISTRAR CONSOLA

                    if (tienda == null) {
                        System.out.println("Primero debes crear la tienda.");
                        break;
                    }

                    System.out.print("Código: ");
                    String codC = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombreC = sc.nextLine();

                    System.out.print("Precio: ");
                    double precioC = Double.parseDouble(sc.nextLine());

                    System.out.print("Stock: ");
                    int stockC = Integer.parseInt(sc.nextLine());

                    System.out.print("Marca: ");
                    String marca = sc.nextLine();

                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();

                    System.out.print("Almacenamiento (GB): ");
                    int almacenamiento = Integer.parseInt(sc.nextLine());

                    System.out.print("¿Es portátil? (true/false): ");
                    boolean portatil = Boolean.parseBoolean(sc.nextLine());

                    Consola consola = new Consola(
                            codC, nombreC, precioC, LocalDate.now(),
                            stockC, marca, modelo, almacenamiento, portatil
                    );

                    tienda.registrarProducto(consola);

                    break;

                case 4:
                    // REGISTRAR CLIENTE

                    if (tienda == null) {
                        System.out.println("Primero debes crear la tienda.");
                        break;
                    }

                    System.out.print("DNI: ");
                    String dni = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Número de socio: ");
                    String numSocio = sc.nextLine();

                    System.out.print("Dirección: ");
                    String direccionCliente = sc.nextLine();

                    System.out.print("Fecha de nacimiento (AAAA-MM-DD): ");
                    LocalDate nacimiento = LocalDate.parse(sc.nextLine());

                    Cliente cliente = new Cliente(
                            dni, nombre, numSocio,
                            direccionCliente, nacimiento
                    );

                    tienda.registrarCliente(cliente);

                    break;

                case 5:
                    // REALIZAR COMPRA

                    if (tienda == null) {
                        System.out.println("Primero debes crear la tienda.");
                        break;
                    }

                    System.out.print("Código del producto: ");
                    String codigoCompra = sc.nextLine();

                    System.out.print("DNI del cliente: ");
                    String dniCompra = sc.nextLine();

                    Producto productoCompra =
                            buscarProducto(tienda, codigoCompra);

                    Cliente clienteCompra =
                            buscarCliente(tienda, dniCompra);

                    if (productoCompra != null && clienteCompra != null) {
                        tienda.comprarProducto(
                                productoCompra, clienteCompra
                        );
                    } else {
                        System.out.println("Producto o cliente no encontrado.");
                    }

                    break;

                case 6:
                    // DEVOLVER PRODUCTO

                    if (tienda == null) {
                        System.out.println("Primero debes crear la tienda.");
                        break;
                    }

                    System.out.print("Código del producto: ");
                    String codigoDevolucion = sc.nextLine();

                    System.out.print("DNI del cliente: ");
                    String dniDevolucion = sc.nextLine();

                    Producto productoDevolucion =
                            buscarProducto(tienda, codigoDevolucion);

                    Cliente clienteDevolucion =
                            buscarCliente(tienda, dniDevolucion);

                    if (productoDevolucion != null &&
                            clienteDevolucion != null) {

                        tienda.devolverProducto(
                                productoDevolucion, clienteDevolucion
                        );

                    } else {
                        System.out.println("Producto o cliente no encontrado.");
                    }

                    break;

                case 7:
                    // MOSTRAR PRODUCTOS

                    if (tienda != null) {
                        tienda.mostrarProductosRegistrados();
                    } else {
                        System.out.println("No existe ninguna tienda.");
                    }

                    break;

                case 8:
                    // MOSTRAR CLIENTES

                    if (tienda != null) {
                        tienda.mostrarClientesRegistrados();
                    } else {
                        System.out.println("No existe ninguna tienda.");
                    }

                    break;

                case 9:
                    // DAR DE BAJA CLIENTE

                    if (tienda == null) {
                        System.out.println("Primero debes crear la tienda.");
                        break;
                    }

                    System.out.print("DNI del cliente: ");
                    String dniBaja = sc.nextLine();

                    Cliente clienteBaja =
                            buscarCliente(tienda, dniBaja);

                    if (clienteBaja != null) {
                        tienda.darBajaCliente(clienteBaja);
                    } else {
                        System.out.println("Cliente no encontrado.");
                    }

                    break;

                case 10:
                    // DAR DE BAJA PRODUCTO

                    if (tienda == null) {
                        System.out.println("Primero debes crear la tienda.");
                        break;
                    }

                    System.out.print("Código del producto: ");
                    String codigoBaja = sc.nextLine();

                    Producto productoBaja =
                            buscarProducto(tienda, codigoBaja);

                    if (productoBaja != null) {
                        tienda.darBajaProducto(productoBaja);
                    } else {
                        System.out.println("Producto no encontrado.");
                    }

                    break;

                case 11:
                    System.out.println("Saliendo de GameDAW...");
                    break;

                default:
                    System.out.println("Opción incorrecta.");
            }

        } while (opcion != 11);

        sc.close();
    }

    // BUSCAR PRODUCTO POR CÓDIGO

    public static Producto buscarProducto(GameDaw tienda, String codigo) {

        for (Producto p : tienda.getProductosRegistrados()) {

            if (p != null && p.getCod().equalsIgnoreCase(codigo)) {
                return p;
            }
        }

        return null;
    }

    // BUSCAR CLIENTE POR DNI

    public static Cliente buscarCliente(GameDaw tienda, String dni) {

        for (Cliente c : tienda.getClientesRegistrados()) {

            if (c != null && c.getDni().equalsIgnoreCase(dni)) {
                return c;
            }
        }

        return null;
    }
}
