package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RetanguloTest {

    @Test
    void deveCalcularAreaCorretamente() {
        Retangulo retangulo = new Retangulo(10, 5);
        int areaEsperada = 50;


        int areaCalculada = retangulo.calcularArea();


        assertEquals(areaEsperada, areaCalculada, "A área do retângulo deve ser 50 (10 * 5)");
    }

    @Test
    void deveCalcularPerimetroCorretamente() {

        Retangulo retangulo = new Retangulo(7, 3);
        int perimetroEsperado = 20;
        int perimetroCalculado = retangulo.calcularPerimetro();

        assertEquals(perimetroEsperado, perimetroCalculado, "O perímetro do retângulo deve ser 20");
    }

    @Test
    void deveCalcularAreaParaRetanguloQuadrado() {
        Retangulo quadrado = new Retangulo(8, 8);
        int areaEsperada = 64;

        int areaCalculada = quadrado.calcularArea();


        assertEquals(areaEsperada, areaCalculada, "A área do quadrado (8x8) deve ser 64");
    }
}