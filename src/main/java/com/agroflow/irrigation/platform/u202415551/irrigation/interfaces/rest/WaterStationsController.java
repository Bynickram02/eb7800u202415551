package com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest;

import com.agroflow.irrigation.platform.u202415551.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u202415551.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.resources.WaterStationResource;
import com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.transform.WaterStationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * @author Nickolas Ramirez
 */
@RestController
@RequestMapping(value = "/api/v1/water-stations", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Water Stations", description = "Water station endpoints")
@RequiredArgsConstructor
public class WaterStationsController {

    private final WaterStationQueryService waterStationQueryService;

    @GetMapping
    @Operation(summary = "Get all water stations", description = "Returns all water stations with their calculated status")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Water stations retrieved",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = WaterStationResource.class))))
    })
    public ResponseEntity<List<WaterStationResource>> getAllWaterStations() {
        var waterStations = waterStationQueryService.handle(new GetAllWaterStationsQuery());
        return ResponseEntity.ok(waterStations.stream()
                .map(WaterStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList());
    }
}
