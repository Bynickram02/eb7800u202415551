package com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects;

import java.math.BigDecimal;

/**
 * @author Nickolas Ramirez
 */
public record WaterVolume(BigDecimal amount, VolumeUnit unit) {

    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    public WaterVolume {
        if (amount == null) {
            throw new IllegalArgumentException("irrigation.volume.amount.required");
        }
        if (unit == null) {
            throw new IllegalArgumentException("irrigation.volume.unit.required");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("irrigation.volume.amount.negative");
        }
        if (amount.stripTrailingZeros().scale() > 2 || amount.compareTo(MAX_AMOUNT) > 0) {
            throw new IllegalArgumentException("irrigation.volume.amount.invalid");
        }
        amount = amount.setScale(2);
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    public boolean hasSameUnit(WaterVolume other) {
        return unit == other.unit;
    }

    public boolean isLessThan(WaterVolume other) {
        return amount.compareTo(other.amount) < 0;
    }

    public WaterVolume subtract(WaterVolume other) {
        if (!hasSameUnit(other)) {
            throw new IllegalArgumentException("irrigation.volume.unit.mismatch");
        }
        var result = amount.subtract(other.amount);
        if (result.signum() < 0) {
            throw new IllegalArgumentException("irrigation.volume.insufficient");
        }
        return new WaterVolume(result, unit);
    }
}
