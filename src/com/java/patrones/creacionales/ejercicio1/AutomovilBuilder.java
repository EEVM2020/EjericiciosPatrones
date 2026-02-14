package com.java.patrones.creacionales.ejercicio1;

public class AutomovilBuilder {
    private TipoMotorEnum tipoMotor;
    private String color;
    private String llantas;
    private String sistemaSonido;
    private String interiores;
    private boolean techoSolar;
    private boolean navegacionGPS;

    public AutomovilBuilder setColor(String color) {
        this.color = color;
        return this;
    }

    public AutomovilBuilder setInteriores(String interiores) {
        this.interiores = interiores;
        return this;
    }

    public AutomovilBuilder setLlantas(String llantas) {
        this.llantas = llantas;
        return this;
    }

    public AutomovilBuilder setNavegacionGPS(boolean navegacionGPS) {
        this.navegacionGPS = navegacionGPS;
        return this;
    }

    public AutomovilBuilder setSistemaSonido(String sistemaSonido) {
        this.sistemaSonido = sistemaSonido;
        return this;
    }

    public AutomovilBuilder setTechoSolar(boolean techoSolar) {
        this.techoSolar = techoSolar;
        return this;
    }

    public AutomovilBuilder setTipoMotor(TipoMotorEnum tipoMotor) {
        this.tipoMotor = tipoMotor;
        return this;
    }

  public Automovil build(){
        return new Automovil(tipoMotor,color,llantas,sistemaSonido,interiores,techoSolar,navegacionGPS);
  }
}
