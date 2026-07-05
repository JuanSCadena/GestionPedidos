package com.gestionpedidos.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaxCalculatorTest {
    private final TaxCalculator taxCalculator = new TaxCalculator();

    @Test
    void shouldCalculateNormalTax() {
        double result = taxCalculator.calculateTotalWithTax(100.0, 0.19, TaxCalculator.TaxType.NORMAL);
        assertEquals(119.0, result, 0.01);
    }

    @Test
    void shouldCalculatePremiumTax() {
        double result = taxCalculator.calculateTotalWithTax(100.0, 0.19, TaxCalculator.TaxType.PREMIUM);
        assertEquals(128.5, result, 0.01);
    }

    @Test
    void shouldReturnSameValueForNoTax() {
        double result = taxCalculator.calculateTotalWithTax(100.0, 0.19, TaxCalculator.TaxType.NONE);
        assertEquals(100.0, result, 0.01);
    }
}
