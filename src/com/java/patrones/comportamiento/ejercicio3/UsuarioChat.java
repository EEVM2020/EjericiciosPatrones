package com.java.patrones.comportamiento.ejercicio3;

public class UsuarioChat extends Usuario{

    public UsuarioChat(IChatMediator mediator,String nombre){
        super(mediator,nombre);
    }

    @Override
    public void enviarMensaje(String mensaje) {
        System.out.println(this.nombre.toUpperCase()+" : enviando mensaje... ");
        mediator.enviarMensaje(mensaje,this);
    }

    @Override
    public void recibirMensaje(String mensaje) {
        System.out.println("  "+this.nombre.toUpperCase()+" :RECIBIÓ UN MENSAJE : ");
        System.out.println("     MENSAJE : "+mensaje);
    }
}
