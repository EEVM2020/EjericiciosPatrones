package com.java.patrones.comportamiento.ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class ChatGrupal implements IChatMediator{
    private List<Usuario> usuarios;
    public String nombreSala;

    public ChatGrupal(String nombreSala) {
        this.nombreSala=nombreSala;
        this.usuarios = new ArrayList<>();
    }
    @Override
    public void enviarMensaje(String mensaje, Usuario usuarioEmisor) {
        System.out.println("-------NUEVO MENSAJE EN LA SALA "+this.nombreSala.toUpperCase()+"----");
        for (Usuario usuario : usuarios) {
            if (usuario != usuarioEmisor) {
                usuario.recibirMensaje(mensaje);
            }
        }
        System.out.println("------------------------------------------" );
    }

    @Override
    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }
}
