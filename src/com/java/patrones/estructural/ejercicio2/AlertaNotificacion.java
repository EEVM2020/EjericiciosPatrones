package com.java.patrones.estructural.ejercicio2;

public class AlertaNotificacion extends Notificacion{

    public AlertaNotificacion(IPlataforma plataforma){
        super(plataforma);
    }

    @Override
    public void mostrar(String mensaje) {
        System.out.println("-------------------------");
        System.out.println("Mensaje de Alerta!!");
        plataforma.mostrarMensaje(mensaje);
        System.out.println("-------------------------");
    }
}
