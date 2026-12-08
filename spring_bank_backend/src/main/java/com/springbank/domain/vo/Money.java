package com.springbank.domain.vo;

public record Money(long cents) {
    public static Money ofCents(long cents) {
        return new Money(cents);
    }

    public Money add(Money other) {
        return new Money(this.cents + other.cents);
    }

    public Money subtract(Money other) {
        return new Money(this.cents - other.cents);
    }

    public boolean isPositive() {
        return this.cents > 0;
    }

    public static final Money ZERO = new Money(0L);
}
