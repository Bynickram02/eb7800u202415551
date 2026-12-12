package com.agroflow.irrigation.platform.u202415551.irrigation.application.commandservices;

import com.agroflow.irrigation.platform.u202415551.irrigation.application.commands.RegisterSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.Result;

public interface SupplyOrderCommandService {

    Result<SupplyOrder, ApplicationError> handle(RegisterSupplyOrderCommand command);
}
