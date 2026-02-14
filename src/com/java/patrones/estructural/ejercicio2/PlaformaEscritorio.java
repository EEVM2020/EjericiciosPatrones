package com.java.patrones.estructural.ejercicio2;

public class PlaformaEscritorio implements IPlataforma{
    @Override
    public void mostrarMensaje(String mensaje) {
        System.out.println("Mostrando mensaje desde el escritorio!! "+mensaje);
    }
}
