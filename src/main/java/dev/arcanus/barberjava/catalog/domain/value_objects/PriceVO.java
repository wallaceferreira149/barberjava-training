package dev.arcanus.barberjava.catalog.domain.value_objects;

import dev.arcanus.barberjava.shared.domain.exceptions.BarberIllegalArgumentException;

import java.math.BigDecimal;

public record PriceVO(BigDecimal value) {
    public static final PriceVO ZERO = new PriceVO(BigDecimal.ZERO);

    public PriceVO {
        if (value == null || value.compareTo(BigDecimal.ZERO) < 0) {
            throw new BarberIllegalArgumentException("Preço deve ser positivo");
        }
    }
}
