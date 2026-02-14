package com.java.patrones.creacionales.ejercicio1;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        //Patrón builder
        AutomovilBuilder builder ;
        Automovil auto1=new AutomovilBuilder().setColor("Rojo").setTipoMotor(TipoMotorEnum.MOTOR_DIESEL).build();
        System.out.println("auto1 " + auto1.toString());
        Automovil auto2=new AutomovilBuilder().setInteriores("Cuero").setTipoMotor(TipoMotorEnum.MOTOR_DIESEL).build();
        System.out.println("auto2 " + auto2.toString());
    }
}
