package model;

import java.util.Currency;
import java.math.BigDecimal;
import java.util.Objects;

public final class Money {

    private final long amountInMinorUnits;
    private final Currency currency;

    // Constructor
    public Money(long amountInMinorUnits, String currencyCode) {

        if (amountInMinorUnits < 0) {
            throw new IllegalArgumentException("Money cannot be negative");
        }

        this.currency = Currency.getInstance(currencyCode);

        if (currency.getDefaultFractionDigits() < 0) {
            throw new IllegalArgumentException("Unsupported currency precision");
        }

        this.amountInMinorUnits = amountInMinorUnits;
    }

    // Getter for amount
    public long getAmountInMinorUnits() {
        return amountInMinorUnits;
    }

    // Getter for currency
    public Currency getCurrency() {
        return currency;
    }

    // Addition
    public Money add(Money other) {

        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException("Cannot add different currencies");
        }

        long total = Math.addExact(
                amountInMinorUnits,
                other.amountInMinorUnits
        );

        return new Money(total, currency.getCurrencyCode());
    }

    // Subtraction
    public Money subtract(Money other) {

        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException("Cannot subtract different currencies");
        }

        if (amountInMinorUnits < other.amountInMinorUnits) {
            throw new IllegalArgumentException("Insufficient amount");
        }

        long total = amountInMinorUnits - other.amountInMinorUnits;

        return new Money(total, currency.getCurrencyCode());
    }

    // Multiplication
    public Money multiply(long number) {

        long total = Math.multiplyExact(amountInMinorUnits, number);

        return new Money(total, currency.getCurrencyCode());
    }

    // Allocation
    public Money[] allocate(int parts) {

        if (parts <= 0) {
            throw new IllegalArgumentException("Invalid number of parts");
        }

        Money result[] = new Money[parts];

        long amount = amountInMinorUnits / parts;
        long remainder = amountInMinorUnits % parts;

        for (int i = 0; i < parts; i++) {

            if (i < remainder) {
                result[i] = new Money(amount + 1, currency.getCurrencyCode());
            } else {
                result[i] = new Money(amount, currency.getCurrencyCode());
            }
        }

        return result;
    }

    // Equality
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Money other = (Money) obj;

        return amountInMinorUnits == other.amountInMinorUnits
                && currency.equals(other.currency);
    }

    // Hash code
    @Override
    public int hashCode() {
        return Objects.hash(amountInMinorUnits, currency);
    }

    // Display money
    @Override
    public String toString() {

        int digits = currency.getDefaultFractionDigits();

        BigDecimal amount =
                BigDecimal.valueOf(amountInMinorUnits, digits);

        return currency.getCurrencyCode() + " " + amount;
    }
}