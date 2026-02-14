package com.java.patrones.estructural.ejercicio2;

public class AdvertenciaNotificacion extends Notificacion {

    public AdvertenciaNotificacion(IPlataforma plataforma){
        super(plataforma);
    }

    @Override
    public void mostrar(String mensaje) {
        System.out.println("-------------------------");
        System.out.println("Mensaje de Advertencia");
        plataforma.mostrarMensaje(mensaje);
        System.out.println("-------------------------");
    }
}
