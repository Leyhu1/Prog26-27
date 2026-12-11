import model.*;
import util.Validador;

void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Bienvenidos a la Resistencia");
    final String deiPattern = "[0-9]{8}[A-Z]{1}";
    final String codigoPattern = "[A-Z]{2}[-]{1}[0-9]{3}[a-z]{1}";
    final String indicativoPattern = "[A-Z]{3-10}";
    int horasDeVuelo;
    double punteria;
    double maniobra;
    double estrategia;
    double liderazgo;
    Escuadron nuevoEscuadron = null;
    Comandante nuevoHumanoide = null;
    Flota nuevaFlota = null;
    System.out.println("Primero debes crear la Flota rebelde");
    String nombreFlota = Validador.leerTextoPantalla("introduzca el nombre");
    String codigoFlota = Validador.comprobarPatronRepetidamente(codigoPattern, "Introduzca el Codigo");
    System.out.println("introduce el numero de pilotos maximos en tu flota");
    int maximoPilotos = scanner.nextInt();
    System.out.println("ahora debes de crear a un Almirante");
    String nombreAlmirante = Validador.leerTextoPantalla("introduzca el nombre");
    LocalDate fechaDeNacimiento = Validador.fechaconformato();
    String DEI = Validador.comprobarPatronRepetidamente(deiPattern, "Introduzca el dei");
    System.out.println("Planeta de origen");
    String planeta = scanner.nextLine();
    String indicativoAlmirante = Validador.comprobarPatronRepetidamente(indicativoPattern, "Introduzca el Indicativo");
    do {
        System.out.println("introduzca sus horas de vuelo");
        horasDeVuelo = scanner.nextInt();

    }while (horasDeVuelo < 0);

    do {
        System.out.println("introduzca su punteria");
        punteria = scanner.nextInt();

    }while (punteria < 0 && punteria > 100);
    do {
        System.out.println("introduzca su maniobra");
        maniobra = scanner.nextInt();

    }while (maniobra < 0 && maniobra > 100);

    do {
        System.out.println("introduzca su estrategia");
        estrategia = scanner.nextInt();

    }while (estrategia < 0 && estrategia > 100);
    do {
        System.out.println("introduzca su Liderazgo");
        liderazgo = scanner.nextInt();

    }while (liderazgo < 0 && liderazgo > 100);
    for (int i = 0; i < 1; i++) {
        System.out.println("seleccione la Nave:\n" + "1)Caza\n" + "2)Bombardero\n" + "3)Explorador\n" + "4)Transporte\n" + "5)Interceptor\n");

        int tipoNave = scanner.nextInt();
        if (tipoNave == 1) {
            nuevoHumanoide = new Comandante(nombreAlmirante, fechaDeNacimiento, DEI, planeta, TipoNave.CAZA, Rango.ALMIRANTE, indicativoAlmirante, LocalDate.now(), horasDeVuelo, punteria, maniobra, estrategia, liderazgo);
        }
        if (tipoNave == 2) {
            nuevoHumanoide = new Comandante(nombreAlmirante, fechaDeNacimiento, DEI, planeta, TipoNave.BOMBARDERO, Rango.ALMIRANTE, indicativoAlmirante, LocalDate.now(), horasDeVuelo, punteria, maniobra, estrategia, liderazgo);
        }
        if (tipoNave == 3) {
            nuevoHumanoide = new Comandante(nombreAlmirante, fechaDeNacimiento, DEI, planeta, TipoNave.EXPLORADOR, Rango.ALMIRANTE, indicativoAlmirante, LocalDate.now(), horasDeVuelo, punteria, maniobra, estrategia, liderazgo);
        }
        if (tipoNave == 4) {
            nuevoHumanoide = new Comandante(nombreAlmirante, fechaDeNacimiento, DEI, planeta, TipoNave.TRANSPORTE, Rango.ALMIRANTE, indicativoAlmirante, LocalDate.now(), horasDeVuelo, punteria, maniobra, estrategia, liderazgo);
        }
        if (tipoNave == 5) {
            nuevoHumanoide = new Comandante(nombreAlmirante, fechaDeNacimiento, DEI, planeta, TipoNave.INTERCEPTOR, Rango.ALMIRANTE, indicativoAlmirante, LocalDate.now(), horasDeVuelo, punteria, maniobra, estrategia, liderazgo);
        }
        else if (tipoNave > 5 && tipoNave < 1) {
            System.out.println("Porfavor, eliga una de las categorias que se muestren en pantalla");
        }

    }
    nuevaFlota = new Flota(nombreFlota, codigoFlota, LocalDate.now(), nuevoHumanoide, maximoPilotos);

    String opcion;


    do {
        String [] opciones = {"1. Crear escuadrón.", "2. Crear y Asignar piloto a un escuadrón.", "3. Mostrar el número total de personal de la flota.", "4.  Mostrar información de un escuadrón (por código).",
                "5. Mostrar información de todos los escuadrones.", "6. Mostrar información de toda la flota.", "7. Mostrar estadísticas de la flota.", "8. Promocionar a un piloto (de entre todos los escuadrones y la reserva).",
                "9. Mover un piloto a la reserva.", "10. Salir de la aplicación."};

        opcion = Validador.generarMenuOpciones(opciones);
        switch (opcion){

            default:
                System.out.println("Por favor, elige una de las siguientes opciones");
        }

    }while (!opcion.equalsIgnoreCase("10"));

}
