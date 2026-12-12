package com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects;

public enum VolumeUnit {
    M3,
    L;

    public static VolumeUnit fromValue(String value) {
        if (value == null) {
            throw new IllegalArgumentException("irrigation.volume.unit.required");
        }
        for (var unit : values()) {
            if (unit.name().equals(value)) {
                return unit;
            }
        }
        throw new IllegalArgumentException("irrigation.volume.unit.invalid");
    }
}
