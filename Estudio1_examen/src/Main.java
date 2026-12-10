//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.time.LocalDate;
void main() {

    System.out.println("Bienvenidos a VideoDaw");
    final String dniPattern = "[0-9]{8}[A-Z]{1}";
    final String cifPattern = "[A-Z]{1}[0-9]{8}";
    Scanner scanner = new Scanner(System.in);
    String opcion;

    GameDaw game = null;
    Cliente nuevoCliente = null;
    Producto nuevoProducto = null;

    do {
        String [] opciones = {"1. Crear y registrar VideoClub en la franquicia.", "2. Registrar videojuego en videoclub.", "3. registrar consola", "4.  Crear y registrar cliente en videoclub.",
                "5. realizar compra.", "6.devolver compra.", "7. mostrar todos los productos.", "8. mostrar clientes",
                "9. dar baja cliente.", "10.dar baja producto.", "11. Salir"};

        opcion = MiUtils.generarMenuOpciones(opciones);
        switch (opcion){
            case "1":
                String cif = MiUtils.comprobarPatronRepetidamente(cifPattern, "Introduzca el CIF del Videoclub");
                String direccionGameDaw = MiUtils.leerTextoPantalla("Añade la direccion");

                game = new GameDaw(cif, direccionGameDaw);
                System.out.println(game.mostrarInfoGameDaw());
                break;
            case "2":
                if (game != null) {
                    scanner = new Scanner(System.in);
                    String titulo = MiUtils.leerTextoPantalla("Añade el Titulo");
                    String cod = MiUtils.leerTextoPantalla("Añade el Codigo");
                    System.out.println("Añade el precio");
                    double precio = scanner.nextDouble();
                    String plataforma = MiUtils.leerTextoPantalla("Añade el plataforma");
                    String pegi = MiUtils.leerTextoPantalla("Añade el Pegi");
                    for (int i = 0; i < 1; i++) {
                        System.out.println("seleccione el genero de la pelicula:\n" + "1)Comedia\n" + "2)Accion\n" + "3)Romance\n" + "4)Animada\n" + "5)SCIFI\n" + "6)Terror\n" + "7)Biografia\n" + "8)Infantil\n" + "9)Suspense");

                        int tipoGenero = scanner.nextInt();
                        if (tipoGenero == 1) {
                            nuevoProducto = new Videojuego(titulo, cod, precio, LocalDate.now(), 10, plataforma, Genero.ACCION, pegi);
                        }
                        if (tipoGenero == 2) {
                            nuevoProducto = new Videojuego(titulo, cod, precio, LocalDate.now(), 10, plataforma, Genero.AVENTURA, pegi);
                        }
                        if (tipoGenero == 3) {
                            nuevoProducto = new Videojuego(titulo, cod, precio, LocalDate.now(), 10, plataforma, Genero.DEPORTES, pegi);
                        }
                        if (tipoGenero == 4) {
                            nuevoProducto = new Videojuego(titulo, cod, precio, LocalDate.now(), 10, plataforma, Genero.RPG, pegi);
                        }
                        if (tipoGenero == 5) {
                            nuevoProducto = new Videojuego(titulo, cod, precio, LocalDate.now(), 10, plataforma, Genero.ESTRATEGIA, pegi);
                        }
                        else if (tipoGenero > 5 && tipoGenero < 1) {
                            System.out.println("Porfavor, eliga una de las categorias que se muestren en pantalla");
                        }
                    }
                    if (nuevoProducto != null) {
                        System.out.println("Se ha registrado la pelicula");
                        System.out.println(nuevoProducto.mostrarInfoProducto());
                        game.registrarProducto(nuevoProducto);
                    }
                } else {
                    System.out.println("Registra el videoclub antes de registrar una pelicula");
                }
                break;
            case "3":
                if (game != null) {
                    scanner = new Scanner(System.in);
                    String titulo = MiUtils.leerTextoPantalla("Añade el Titulo");
                    String cod = MiUtils.leerTextoPantalla("Añade el Codigo");
                    System.out.println("Añade el precio");
                    double precio = scanner.nextDouble();
                    String marca = MiUtils.leerTextoPantalla("Añade el marca");
                    String modelo = MiUtils.leerTextoPantalla("Añade el modelo");
                    System.out.println("Añade el precio");
                    double almacenamiento = scanner.nextDouble();

                    nuevoProducto = new Consola(titulo, cod, precio, LocalDate.now(), 10, marca, modelo, almacenamiento);
                    if (nuevoProducto != null) {
                        System.out.println("Se ha registrado la pelicula");
                        System.out.println(nuevoProducto.mostrarInfoProducto());
                        game.registrarProducto(nuevoProducto);
                    }
                } else {
                    System.out.println("Registra el videoclub antes de registrar una pelicula");
                }
                break;
            case "7":
                System.out.println(game.mostrarProductos());

                break;

        }
    } while (!opcion.equalsIgnoreCase("11"));

}
