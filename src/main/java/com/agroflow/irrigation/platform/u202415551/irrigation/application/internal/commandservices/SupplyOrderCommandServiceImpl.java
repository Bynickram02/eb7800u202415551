package com.agroflow.irrigation.platform.u202415551.irrigation.application.internal.commandservices;

import com.agroflow.irrigation.platform.u202415551.irrigation.application.commands.RegisterSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202415551.irrigation.application.commandservices.SupplyOrderCommandService;
import com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202415551.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u202415551.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.ApplicationErrorException;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

/**
 * @author Nickolas Ramirez
 */
@Service
@RequiredArgsConstructor
public class SupplyOrderCommandServiceImpl implements SupplyOrderCommandService {

    private final WaterStationRepository waterStationRepository;
    private final SupplyOrderRepository supplyOrderRepository;

    @Override
    @Transactional
    public Result<SupplyOrder, ApplicationError> handle(RegisterSupplyOrderCommand command) {
        var order = new SupplyOrder(
                command.stationId(), command.farmCode(), command.requestedVolume(), command.requestedAt());

        var waterStation = waterStationRepository.findById(command.stationId());
        if (waterStation.isEmpty()) {
            return Result.failure(ApplicationError.notFound("water_station", String.valueOf(command.stationId())));
        }

        var error = WaterStationSupplyRules.validate(waterStation.get(), command.requestedVolume());
        if (error.isPresent()) {
            return Result.failure(error.get());
        }

        try {
            return Result.success(supplyOrderRepository.save(order));
        } catch (ApplicationErrorException ex) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.failure(ex.getError());
        }
    }
}
