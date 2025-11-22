package com.techmarket;
//Hecho por: Brahian Ospina, Sebastian Higuita, Andres Trujillo

// Clase principal donde se ejecuta el programa
public class VentaComputadoresApp {

    // Método main: punto de entrada del programa
    public static void main(String[] args) {

        // ====== CREACIÓN DE DISPOSITIVOS ======
        // Se crean ratones, teclados y monitores que luego se usarán en los equipos

        Raton raton1 = new Raton("USB", "Logitech");  // Ratón #1
        Teclado teclado1 = new Teclado("USB", "Redragon");  // Teclado #1
        Monitor monitor1 = new Monitor("Samsung", 24);  // Monitor #1 de 24 pulgadas

        Raton raton2 = new Raton("Bluetooth", "HP");  // Ratón #2
        Teclado teclado2 = new Teclado("USB", "Genius");  // Teclado #2
        Monitor monitor2 = new Monitor("LG", 27);  // Monitor #2 de 27 pulgadas


        // ====== CREACIÓN DE COMPUTADORAS ======
        // Las computadoras se forman por un monitor, teclado y ratón

        Computadora computadora1 = new Computadora("Gamer Pro X1", monitor1, teclado1, raton1);
        Computadora computadora2 = new Computadora("Ofimática Plus", monitor2, teclado2, raton2);


        // ====== CREACIÓN DE ÓRDENES ======

        // Primera orden
        Orden orden1 = new Orden();
        orden1.agregarComputadora(computadora1);
        orden1.agregarComputadora(computadora2);

        // Segunda orden
        Orden orden2 = new Orden();
        orden2.agregarComputadora(computadora2);   // Se usa la misma computadora como ejemplo

        // ====== MOSTRAR ÓRDENES ======
        System.out.println("MOSTRANDO ÓRDENES CREADAS:\n");

        orden1.mostrarOrden();  // Muestra todas las computadoras de la orden 1
        orden2.mostrarOrden();  // Muestra la orden 2
    }
}

