package com.java.patrones.estructural.ejercicio2;

public abstract class Notificacion {

    protected IPlataforma plataforma;

    public Notificacion(IPlataforma plataforma) {
        this.plataforma = plataforma;
    }

    public void setPlataforma(IPlataforma plataforma) {
        this.plataforma = plataforma;
    }

    public abstract void mostrar(String mensaje);
}
