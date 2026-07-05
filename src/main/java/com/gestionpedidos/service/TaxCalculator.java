package com.gestionpedidos.service;

public class TaxCalculator {
    private static final double PREMIUM_MULTIPLIER = 1.5;

    public double calculateTotalWithTax(double subtotal, double taxRate, TaxType taxType) {
        switch (taxType) {
            case NORMAL:
                return subtotal + (subtotal * taxRate);
            case PREMIUM:
                return subtotal + (subtotal * taxRate * PREMIUM_MULTIPLIER);
            case NONE:
                return subtotal;
            default:
                return subtotal;
        }
    }

    public enum TaxType {
        NORMAL, PREMIUM, NONE
    }
}
