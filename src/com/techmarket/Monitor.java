package com.techmarket;

// Clase que representa un monitor
public class Monitor {

    // Contador para asignar IDs únicos
    private static int contadorMonitores = 0;

    // ID único del monitor
    private int idMonitor;

    // Marca del monitor
    private String marca;

    // Tamaño del monitor en pulgadas
    private double tamaño;

    // Constructor que recibe marca y tamaño
    public Monitor(String marca, double tamaño) {
        this.idMonitor = ++contadorMonitores; // Asigna ID automático
        this.marca = marca; // Marca ingresada
        this.tamaño = tamaño; // Tamaño ingresado
    }

    // Getters y setters
    public int getIdMonitor() {
        return idMonitor;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getTamaño() {
        return tamaño;
    }

    public void setTamaño(double tamaño) {
        this.tamaño = tamaño;
    }

    // Método toString para imprimir la información del monitor
    @Override
    public String toString() {
        return "Monitor #" + idMonitor + " [Marca: " + marca + ", Tamaño: " + tamaño + " pulgadas]";
    }
}

