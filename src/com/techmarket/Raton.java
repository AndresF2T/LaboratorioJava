package com.techmarket;

// Clase que representa un ratón y hereda de DispositivoEntrada
public class Raton extends DispositivoEntrada {

    // Variable estática para generar IDs únicos automáticamente
    private static int contadorRatones = 0;

    // Identificador único de cada ratón
    private int idRaton;

    // Constructor que recibe tipoEntrada y marca
    public Raton(String tipoEntrada, String marca) {
        super(tipoEntrada, marca); // Llama al constructor padre
        this.idRaton = ++contadorRatones; // Incrementa y asigna ID único
    }

    // Getter del ID
    public int getIdRaton() {
        return idRaton;
    }

    // Sobrescritura de toString para mostrar información más completa
    @Override
    public String toString() {
        return "Ratón #" + idRaton + " [" + super.toString() + "]";
    }
}


