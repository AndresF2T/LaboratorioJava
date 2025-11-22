package com.techmarket;

// Clase base que representa cualquier dispositivo de entrada (teclado, ratón)
public class DispositivoEntrada {

    // Atributo que indica el tipo de conexión: USB, Bluetooth, etc.
    private String tipoEntrada;

    // Marca del dispositivo: Logitech, Redragon, HP, etc.
    private String marca;

    // Constructor que recibe ambos atributos
    public DispositivoEntrada(String tipoEntrada, String marca) {
        this.tipoEntrada = tipoEntrada; // Asigna el tipo ingresado
        this.marca = marca; // Asigna la marca ingresada
    }

    // Getter para tipoEntrada
    public String getTipoEntrada() {
        return tipoEntrada;
    }

    // Setter para tipoEntrada
    public void setTipoEntrada(String tipoEntrada) {
        this.tipoEntrada = tipoEntrada;
    }

    // Getter para marca
    public String getMarca() {
        return marca;
    }

    // Setter para marca
    public void setMarca(String marca) {
        this.marca = marca;
    }

    // Método toString para imprimir la información del dispositivo
    @Override
    public String toString() {
        return "Tipo de entrada: " + tipoEntrada + ", Marca: " + marca;
    }
}
