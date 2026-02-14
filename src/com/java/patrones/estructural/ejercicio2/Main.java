package com.java.patrones.estructural.ejercicio2;

public class Main {
//patrón bridge
    public static void main(String[] args) {
        String mensaje="Mensaje de prueba a mostrar";
        IPlataforma plataformaWeb=new PlataformaWeb();
        IPlataforma plataformaMovil=new PlaformaMovil();

        Notificacion notificacion= new AdvertenciaNotificacion(plataformaWeb);
        notificacion.mostrar(mensaje);

        notificacion.setPlataforma(plataformaMovil);
        notificacion.mostrar(mensaje);

        IPlataforma plataformaEscritorio=new PlaformaEscritorio();

        notificacion= new ConfirmacionNotificacion(plataformaEscritorio);
        notificacion.mostrar(mensaje);

    }
}
