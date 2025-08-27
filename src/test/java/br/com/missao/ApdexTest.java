package br.com.missao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ApdexTest {
    private Apdex apdex;

    @BeforeEach
    public void arrange() {
        this.apdex = new Apdex();
    }

    @Test
    public void testValidarApdexExcelente() {
        double result = apdex.validarApdex(556071, 0, 556071);
        assertEquals(1.0, result, 0.01);
    }

    @Test
    public void testValidarApdexBom() {
        double result = apdex.validarApdex(490000, 66142, 556071);
        assertEquals(0.93, result, 0.01);
    }

    @Test
    public void testValidarApdexRazoavel() {
        double result = apdex.validarApdex(330000, 226142, 556071);
        assertEquals(0.75, result, 0.01);
    }

    @Test
    public void testValidarApdexRuim() {
        double result = apdex.validarApdex(200000, 356071, 556071);
        assertEquals(0.62, result, 0.01);
    }

    @Test
    public void testValidarApdexInaceitavel() {
        double result = apdex.validarApdex(0, 500000, 556071);
        assertEquals(0.45, result, 0.01);
    }
}
