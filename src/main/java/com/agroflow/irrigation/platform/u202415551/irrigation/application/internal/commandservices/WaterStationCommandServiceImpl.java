package com.agroflow.irrigation.platform.u202415551.irrigation.application.internal.commandservices;

import com.agroflow.irrigation.platform.u202415551.irrigation.application.commands.AssignOrderToWaterStationCommand;
import com.agroflow.irrigation.platform.u202415551.irrigation.application.commands.SeedWaterStationsCommand;
import com.agroflow.irrigation.platform.u202415551.irrigation.application.commandservices.WaterStationCommandService;
import com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202415551.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.Result;
import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.VolumeUnit;
import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.WaterVolume;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Nickolas Ramirez
 */
@Service
@RequiredArgsConstructor
public class WaterStationCommandServiceImpl implements WaterStationCommandService {

    private final WaterStationRepository waterStationRepository;

    @Override
    @Transactional
    public void handle(SeedWaterStationsCommand command) {
        if (waterStationRepository.count() > 0) {
            return;
        }
        List.of(
                new WaterStation("AF-310001", "ICA01", new WaterVolume(new BigDecimal("75"), VolumeUnit.M3)),
                new WaterStation("AF-310002", "ICA02", new WaterVolume(new BigDecimal("95000"), VolumeUnit.L)),
                new WaterStation("AF-310003", "ICA03", new WaterVolume(new BigDecimal("0"), VolumeUnit.M3)),
                new WaterStation("AF-310004", "ICA04", new WaterVolume(new BigDecimal("42.75"), VolumeUnit.M3))
        ).forEach(waterStationRepository::save);
    }

    @Override
    @Transactional
    public Result<Long, ApplicationError> handle(AssignOrderToWaterStationCommand command) {
        var found = waterStationRepository.findById(command.stationId());
        if (found.isEmpty()) {
            return Result.failure(ApplicationError.notFound("water_station", String.valueOf(command.stationId())));
        }
        var waterStation = found.get();
        if (waterStation.hasProcessedOrder(command.orderId())) {
            return Result.success(waterStation.getId());
        }
        var error = WaterStationSupplyRules.validate(waterStation, command.requestedVolume());
        if (error.isPresent()) {
            return Result.failure(error.get());
        }
        waterStation.reduceAvailableVolume(command.requestedVolume());
        waterStation.assignActiveOrder(command.orderId());
        waterStationRepository.save(waterStation);
        return Result.success(waterStation.getId());
    }
}
