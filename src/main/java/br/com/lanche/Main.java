package br.com.lanche;

public class Main {
    public static void main(String[] args) {

        Quadrado quadrado = new Quadrado(20);
        System.out.println("Área do quadrado: " + quadrado.calcularArea());

        QuadradoParaCirculo adaptado = new QuadradoParaCirculo(quadrado);
        System.out.println("Área do círculo via adapter: " + adaptado.calcularArea());
    }
}
