package com.example.preciodeterreno;

/**
 * Clase de modelo que representa un terreno y calcula su precio.
 */
public class Terreno {
    private double largo;
    private double ancho;
    private double precioPorMetro;

    public Terreno(double largo, double ancho, double precioPorMetro) {
        this.largo = largo;
        this.ancho = ancho;
        this.precioPorMetro = precioPorMetro;
    }

    /**
     * Calcula el área del terreno (Largo * Ancho).
     * @return El área en metros cuadrados.
     */
    public double calcularArea() {
        return largo * ancho;
    }

    /**
     * Calcula el precio total del terreno (Área * Precio por Metro).
     * @return El precio total.
     */
    public double calcularPrecio() {
        return calcularArea() * precioPorMetro;
    }
}
