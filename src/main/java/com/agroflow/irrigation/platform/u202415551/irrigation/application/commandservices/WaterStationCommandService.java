package com.agroflow.irrigation.platform.u202415551.irrigation.application.commandservices;

import com.agroflow.irrigation.platform.u202415551.irrigation.application.commands.AssignOrderToWaterStationCommand;
import com.agroflow.irrigation.platform.u202415551.irrigation.application.commands.SeedWaterStationsCommand;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.Result;

public interface WaterStationCommandService {

    void handle(SeedWaterStationsCommand command);

    Result<Long, ApplicationError> handle(AssignOrderToWaterStationCommand command);
}
