package com.java.patrones.comportamiento.ejercicio3;

import java.util.List;

public abstract class Usuario {

    protected IChatMediator mediator;
    protected String nombre;


    public Usuario(IChatMediator mediator,String nombre){
        this.mediator=mediator;
        this.nombre=nombre;
    }

    public abstract void enviarMensaje(String mensaje);
    public abstract void recibirMensaje(String mensaje);
}
