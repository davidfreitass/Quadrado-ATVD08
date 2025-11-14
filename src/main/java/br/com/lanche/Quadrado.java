package br.com.lanche;

public class Quadrado implements FormaGeometrica {

    private final double lado;

    public Quadrado(double lado) {
        this.lado = lado;
    }

    public double getLado() {
        return lado;
    }

    public double calcularArea() {
        return lado * lado;
    }
}
