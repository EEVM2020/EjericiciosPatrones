package com.java.patrones.estructural.ejercicio2;

public class ConfirmacionNotificacion extends Notificacion{

    public ConfirmacionNotificacion(IPlataforma plataforma){
        super(plataforma);
    }

    @Override
    public void mostrar(String mensaje) {
        System.out.println("-------------------------");
        System.out.println("Mensaje de confirmación");
        plataforma.mostrarMensaje(mensaje);
        System.out.println("-------------------------");
    }
}
