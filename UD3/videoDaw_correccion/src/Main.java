//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    System.out.println("Bienvenidos a VideoDaw");
    final String dniPattern = "[0-9]{8}[A-Z]{1}";
    final String cifPattern = "[A-Z]{1}[0-9]{8}";
    Scanner scanner = new Scanner(System.in);
    String opcion;

    VideoDaw videoClub = null;
    Cliente nuevoCliente = null;
    Pelicula nuevaPelicula = null;
    do {
        String [] opciones = {"1. Crear y registrar VideoClub en la franquicia.", "2. Registrar película en videoclub.", "3. Crear y registrar cliente en videoclub.", "4.  Alquilar película.",
                "5. Devolver película.", "6. Dar de baja cliente.", "7. Dar de baja película.", "8. Salir"};

        opcion = MyUtils.generarMenuOpciones(opciones);
        switch (opcion) {
            case "1":
                String cif = MyUtils.comprobarPatronRepetidamente(cifPattern, "Introduzca el CIF del Videoclub");
                String direccion = MyUtils.leerTextoPantalla("Añade la direccion");
                LocalDateTime fechaAlta = LocalDateTime.now();
                videoClub = new VideoDaw(cif, direccion, fechaAlta);
                System.out.println(videoClub.mostrarInfoVideoDaw());
                break;
            case "2":
                if (videoClub != null) {
                    scanner = new Scanner(System.in);
                    String titulo = MyUtils.leerTextoPantalla("Añade el Titulo");
                    String codigo = MyUtils.leerTextoPantalla("añado el codigo");
                    for (int i = 0; i < 1; i++) {
                        System.out.println("seleccione el genero de la pelicula:\n" + "1)ACCION\n" + "2)AVENTURA\n" + "3)FANTASIA\n" + "4)SCIFI\n" + "5)TERROR\n" + "6)DRAMA\n" + "7)COMEDIA\n" + "8)THRILLER");

                        int tipoGenero = scanner.nextInt();
                        if (tipoGenero == 1) {
                            nuevaPelicula = new Pelicula(titulo, codigo, Genero.ACCION, LocalDate.now());
                        }
                        if (tipoGenero == 2) {
                            nuevaPelicula = new Pelicula(titulo, Genero.AVENTURA);
                        }
                        if (tipoGenero == 3) {
                            nuevaPelicula = new Pelicula(titulo, Genero.FANTASIA);
                        }
                        if (tipoGenero == 4) {
                            nuevaPelicula = new Pelicula(titulo, Genero.SCIFI);
                        }
                        if (tipoGenero == 5) {
                            nuevaPelicula = new Pelicula(titulo, Genero.TERROR);
                        }
                        if (tipoGenero == 6) {
                            nuevaPelicula = new Pelicula(titulo, Genero.DRAMA);
                        }
                        if (tipoGenero == 7) {
                            nuevaPelicula = new Pelicula(titulo, Genero.COMEDIA);
                        }
                        if (tipoGenero == 8) {
                            nuevaPelicula = new Pelicula(titulo, Genero.THRILLER);
                        } else if (tipoGenero > 8 && tipoGenero < 1) {
                            System.out.println("Porfavor, eliga una de las categorias que se muestren en pantalla");
                        }
                    }
                    if (nuevaPelicula != null) {
                        System.out.println("Se ha registrado la pelicula");
                        System.out.println(nuevaPelicula.mostrarInfoPelicula());
                        videoClub.registrarPelicula(nuevaPelicula);
                    }
                } else {
                    System.out.println("Registra el videoclub antes de registrar una pelicula");
                }
                break;
        }
    } while (!opcion.equalsIgnoreCase("8"));
}
