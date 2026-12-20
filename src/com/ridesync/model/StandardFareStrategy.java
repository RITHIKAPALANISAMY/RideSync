
package com.ridesync.model;

import java.math.BigDecimal;

public class StandardFareStrategy extends FareStrategy {

    @Override
    public BigDecimal calculateFare(BigDecimal baseFare) {
        return baseFare;
    }
}
