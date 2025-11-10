package com.example.preciodeterreno;



import org.junit.Test;

import static org.junit.Assert.assertEquals;

 public class PruebaTerreno {

    @Test
    public void calcularArea() {
        Terreno terreno = new Terreno(40, 20, 50);
        assertEquals(800, terreno.calcularArea(), 0.00000001);
    }

    @Test
    public void calcularPrecio() {
        Terreno terreno = new Terreno(40, 20, 50);
        assertEquals(40000,terreno.calcularPrecio(), 0.00000001);
    }
}

