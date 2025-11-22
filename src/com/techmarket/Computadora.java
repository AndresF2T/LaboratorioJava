package com.techmarket;

// Clase que representa una computadora completa
// Está compuesta por un monitor, un teclado y un ratón
public class Computadora {

    // Contador estático para generar un ID único para cada computadora
    private static int contadorComputadoras = 0;

    // Atributos privados de la clase
    private int idComputadora;      // Identificador único
    private String nombre;          // Nombre o modelo del equipo
    private Monitor monitor;        // Composición: un Monitor
    private Teclado teclado;        // Composición: un Teclado
    private Raton raton;            // Composición: un Ratón

    // Constructor que recibe el nombre y los componentes
    public Computadora(String nombre, Monitor monitor, Teclado teclado, Raton raton) {
        this.idComputadora = ++contadorComputadoras; // Asigna ID único
        this.nombre = nombre; // Asigna el nombre o modelo
        this.monitor = monitor; // Asigna monitor
        this.teclado = teclado; // Asigna teclado
        this.raton = raton; // Asigna ratón
    }

    // Getters y Setters

    public int getIdComputadora() {
        return idComputadora; // Retorna el ID
    }

    public String getNombre() {
        return nombre; // Retorna nombre
    }

    public void setNombre(String nombre) {
        this.nombre = nombre; // Modifica nombre
    }

    public Monitor getMonitor() {
        return monitor; // Retorna monitor
    }

    public void setMonitor(Monitor monitor) {
        this.monitor = monitor; // Modifica monitor
    }

    public Teclado getTeclado() {
        return teclado; // Retorna teclado
    }

    public void setTeclado(Teclado teclado) {
        this.teclado = teclado; // Modifica teclado
    }

    public Raton getRaton() {
        return raton; // Retorna ratón
    }

    public void setRaton(Raton raton) {
        this.raton = raton; // Modifica ratón
    }

    // Método toString para mostrar información completa y legible
    @Override
    public String toString() {

        // Concatenación de todos los datos de la computadora
        return "Computadora #" + idComputadora +
                "\n  Modelo: " + nombre +
                "\n  " + monitor +
                "\n  " + teclado +
                "\n  " + raton + "\n";
    }
}

