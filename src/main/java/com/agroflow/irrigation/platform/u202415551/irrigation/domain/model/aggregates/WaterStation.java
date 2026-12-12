package com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.valueobjects.StationStatus;
import com.agroflow.irrigation.platform.u202415551.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.WaterVolume;
import lombok.Getter;

/**
 * @author Nickolas Ramirez
 */
@Getter
public class WaterStation extends AbstractDomainAggregateRoot<WaterStation> {

    private Long id;
    private Long version;
    private String stationCode;
    private String locationCode;
    private WaterVolume availableVolume;
    private Long activeOrderId;

    public WaterStation(String stationCode, String locationCode, WaterVolume availableVolume) {
        if (stationCode == null || !stationCode.matches("AF-?\\d{6}")) {
            throw new IllegalArgumentException("irrigation.water-station.station-code.invalid");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("irrigation.water-station.location-code.required");
        }
        if (availableVolume == null) {
            throw new IllegalArgumentException("irrigation.volume.amount.required");
        }
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableVolume = availableVolume;
    }

    public static WaterStation reconstitute(
            Long id,
            Long version,
            String stationCode,
            String locationCode,
            WaterVolume availableVolume,
            Long activeOrderId) {
        var waterStation = new WaterStation(stationCode, locationCode, availableVolume);
        waterStation.id = id;
        waterStation.version = version;
        waterStation.activeOrderId = activeOrderId;
        return waterStation;
    }

    public StationStatus getStationStatus() {
        return availableVolume.isPositive() && activeOrderId == null
                ? StationStatus.AVAILABLE
                : StationStatus.UNAVAILABLE;
    }

    public boolean isEligibleForSupply() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    public boolean supportsUnitOf(WaterVolume requested) {
        return availableVolume.hasSameUnit(requested);
    }

    public boolean hasEnoughVolumeFor(WaterVolume requested) {
        return !availableVolume.isLessThan(requested);
    }

    public boolean hasProcessedOrder(Long orderId) {
        return orderId.equals(activeOrderId);
    }

    public void reduceAvailableVolume(WaterVolume requested) {
        this.availableVolume = availableVolume.subtract(requested);
    }

    public void assignActiveOrder(Long orderId) {
        this.activeOrderId = orderId;
    }
}
