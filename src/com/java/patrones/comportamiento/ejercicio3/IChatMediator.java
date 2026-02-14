package com.java.patrones.comportamiento.ejercicio3;

public interface IChatMediator {
    void enviarMensaje(String mensaje,Usuario usuario);
    void adicionarUsuario(Usuario usuario);
}
