package com.java.patrones.estructural.ejercicio2;

public class MensajeNotificacion extends Notificacion{

    public MensajeNotificacion(IPlataforma plataforma) {
        super(plataforma);
    }

    @Override
    public void mostrar(String mensaje) {
        System.out.println("-------------------------");
        System.out.println("Mensaje de notificación");
        plataforma.mostrarMensaje(mensaje);
        System.out.println("-------------------------");
    }
}
