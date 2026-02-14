package com.java.patrones.comportamiento.ejercicio3;

public class Main {

    public static void main(String[] args) {
        //Patrón mediator
        IChatMediator chatGrupal1 = new ChatGrupal("Sala 1");
        IChatMediator chatGrupal2 = new ChatGrupal("Sala 2");

        Usuario usuario1 = new UsuarioChat(chatGrupal1, "Ana");
        Usuario usuario2 = new UsuarioChat(chatGrupal1, "Carlos");
        Usuario usuario3 = new UsuarioChat(chatGrupal1, "Laura");
        Usuario usuario4 = new UsuarioChat(chatGrupal2, "Pedro");
        Usuario usuario5 = new UsuarioChat(chatGrupal2, "Diana");

        chatGrupal1.adicionarUsuario(usuario1);
        chatGrupal1.adicionarUsuario(usuario2);
        chatGrupal1.adicionarUsuario(usuario3);

        chatGrupal2.adicionarUsuario(usuario4);
        chatGrupal2.adicionarUsuario(usuario5);

        usuario1.enviarMensaje("Hola a todos!");
        usuario3.enviarMensaje("Hola Ana!");

        usuario4.enviarMensaje("Este es un mensaje para la sala 2");
    }
}
