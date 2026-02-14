package com.java.patrones.estructural.ejercicio2;

public class PlataformaWeb implements IPlataforma{

    @Override
    public void mostrarMensaje(String mensaje) {
        System.out.println("Mostrando mensaje desde la web!! "+mensaje);
    }
}
