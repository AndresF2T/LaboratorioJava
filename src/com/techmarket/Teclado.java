package com.techmarket;

// Clase que representa un teclado y hereda de DispositivoEntrada
public class Teclado extends DispositivoEntrada {

    // Contador para generar IDs únicos
    private static int contadorTeclados = 0;

    // Identificador único para cada teclado
    private int idTeclado;

    // Constructor que recibe tipoEntrada y marca
    public Teclado(String tipoEntrada, String marca) {
        super(tipoEntrada, marca); // Llama al constructor padre
        this.idTeclado = ++contadorTeclados; // Asigna ID único
    }

    // Getter del ID
    public int getIdTeclado() {
        return idTeclado;
    }

    // Método toString sobrescrito
    @Override
    public String toString() {
        return "Teclado #" + idTeclado + " [" + super.toString() + "]";
    }
}

