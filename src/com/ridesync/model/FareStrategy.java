package com.ridesync.model;

import java.math.BigDecimal;

public abstract class FareStrategy {

    public abstract BigDecimal calculateFare(BigDecimal baseFare);

}