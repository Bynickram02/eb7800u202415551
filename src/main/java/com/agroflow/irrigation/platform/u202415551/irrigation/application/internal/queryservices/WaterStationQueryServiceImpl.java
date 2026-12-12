package com.agroflow.irrigation.platform.u202415551.irrigation.application.internal.queryservices;

import com.agroflow.irrigation.platform.u202415551.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u202415551.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.u202415551.irrigation.domain.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202415551.irrigation.domain.repositories.WaterStationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WaterStationQueryServiceImpl implements WaterStationQueryService {

    private final WaterStationRepository waterStationRepository;

    @Override
    public List<WaterStation> handle(GetAllWaterStationsQuery query) {
        return waterStationRepository.findAll();
    }
}
