package com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u202415551.irrigation.application.commands.RegisterSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.resources.RegisterSupplyOrderResource;
import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.VolumeUnit;
import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public final class RegisterSupplyOrderCommandFromResourceAssembler {

    public static final DateTimeFormatter DATE_TIME_FORMAT =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss").withResolverStyle(ResolverStyle.STRICT);

    private RegisterSupplyOrderCommandFromResourceAssembler() {
    }

    public static RegisterSupplyOrderCommand toCommandFromResource(RegisterSupplyOrderResource resource) {
        var volume = new WaterVolume(
                resource.requestedVolume().amount(),
                VolumeUnit.fromValue(resource.requestedVolume().unit()));
        return new RegisterSupplyOrderCommand(
                resource.stationId(),
                resource.farmCode(),
                volume,
                parseRequestedAt(resource.requestedAt()));
    }

    private static LocalDateTime parseRequestedAt(String value) {
        try {
            return LocalDateTime.parse(value, DATE_TIME_FORMAT);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("irrigation.order.requested-at.invalid");
        }
    }
}
