package az.edu.capstone.commerce.domain.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

public record Money(BigDecimal amount, Currency currency) {

    public static Money azn(String amount) {
        return new Money(new BigDecimal(amount), Currency.getInstance("AZN"));
    }

    public Money {
        Objects.requireNonNull(amount, "amount is required");
        Objects.requireNonNull(currency, "currency is required");
        amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    public Money add(Money other) {
        ensureSameCurrency(other);
        return new Money(amount.add(other.amount), currency);
    }

    public Money multiply(int quantity) {
        return new Money(amount.multiply(BigDecimal.valueOf(quantity)), currency);
    }

    public Money applyDiscount(BigDecimal percentage) {
        BigDecimal multiplier = BigDecimal.ONE.subtract(percentage);
        return new Money(amount.multiply(multiplier), currency);
    }

    private void ensureSameCurrency(Money other) {
        if (!currency.equals(other.currency())) {
            throw new IllegalArgumentException("Currency mismatch");
        }
    }
}
