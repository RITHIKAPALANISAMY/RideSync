package com.ridesync.model;

import java.math.BigDecimal;

public class SurgeFareStrategy extends FareStrategy {

    @Override
    public BigDecimal calculateFare(BigDecimal baseFare) {
        return baseFare.multiply(new BigDecimal("1.5"));
    }
}