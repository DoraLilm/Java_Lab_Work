package Laba5.Patterns;

import Laba5.Models.Fraction;

public class CachedFraction implements FractionOperations {
    private final Fraction original;
    private Double cachedValue;

    public CachedFraction(Fraction original) {
        if (original == null) {
            throw new IllegalArgumentException("Дробь не должна быть null.");
        }
        this.original = original;
    }

    @Override
    public double getValue() {
        if (cachedValue == null) {
            cachedValue = original.getValue();
        }
        return cachedValue;
    }

    @Override
    public void setNumerator(int numerator) {
        original.setNumerator(numerator);
        cachedValue = null;
    }

    @Override
    public void setDenominator(int denominator) {
        original.setDenominator(denominator);
        cachedValue = null;
    }

    @Override
    public String toString() {
        return "Кэшируемая дробь: " + original;
    }
}
