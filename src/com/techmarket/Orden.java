package com.techmarket;

import java.util.ArrayList;
import java.util.List;

// Clase que representa una orden de venta
public class Orden {

    // Contador estático para ID único
    private static int contadorOrdenes = 0;

    // ID de esta orden
    private int idOrden;

    // Lista que almacena objetos de tipo Computadora
    private List<Computadora> computadoras;

    // Constructor de la orden
    public Orden() {
        this.idOrden = ++contadorOrdenes; // Asignación automática de ID
        this.computadoras = new ArrayList<>(); // Inicialización de lista vacía
    }

    // Método para agregar una computadora a la orden
    public void agregarComputadora(Computadora computadora) {
        computadoras.add(computadora); // Agrega a la lista
    }

    // Método para mostrar toda la información de la orden
    public void mostrarOrden() {
        System.out.println("======================================");
        System.out.println("Orden #" + idOrden);
        System.out.println("Computadoras en esta orden:");
        System.out.println("--------------------------------------");

        // Recorrer la lista e imprimir cada computadora
        for (Computadora c : computadoras) {
            System.out.println(c); // Se usa el toString() de Computadora
        }

        System.out.println("Total de computadoras: " + computadoras.size());
        System.out.println("======================================\n");
    }
}

