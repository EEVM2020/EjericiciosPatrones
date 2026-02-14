package com.java.patrones.creacionales.ejercicio1;

public class Automovil {

    private final TipoMotorEnum tipoMotor;
    private final String color;
    private final String llantas;
    private final String sistemaSonido;
    private final String interiores;
    private final boolean techoSolar;
    private final boolean navegacionGPS;

    public Automovil(TipoMotorEnum tipoMotor, String color, String llantas, String sistemaSonido, String interiores, boolean techoSolar, boolean navegacionGPS) {
        this.tipoMotor = tipoMotor;
        this.color = color;
        this.llantas = llantas;
        this.sistemaSonido = sistemaSonido;
        this.interiores = interiores;
        this.techoSolar = techoSolar;
        this.navegacionGPS = navegacionGPS;
    }

    public String getColor() {
        return color;
    }

    public String getInteriores() {
        return interiores;
    }

    public String getLlantas() {
        return llantas;
    }

    public boolean isNavegacionGPS() {
        return navegacionGPS;
    }

    public String getSistemaSonido() {
        return sistemaSonido;
    }

    public boolean isTechoSolar() {
        return techoSolar;
    }

    public TipoMotorEnum getTipoMotor() {
        return tipoMotor;
    }

    @Override
    public String toString() {
        return "Automovil{" +
                "color='" + color + '\'' +
                ", tipoMotor=" + tipoMotor +
                ", llantas='" + llantas + '\'' +
                ", sistemaSonido='" + sistemaSonido + '\'' +
                ", interiores='" + interiores + '\'' +
                ", techoSolar=" + techoSolar +
                ", navegacionGPS=" + navegacionGPS +
                '}';
    }
}
