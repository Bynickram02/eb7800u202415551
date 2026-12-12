package com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest;

import com.agroflow.irrigation.platform.u202415551.irrigation.application.commandservices.SupplyOrderCommandService;
import com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.resources.RegisterSupplyOrderResource;
import com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.resources.SupplyOrderResource;
import com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.transform.RegisterSupplyOrderCommandFromResourceAssembler;
import com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.transform.SupplyOrderResourceFromEntityAssembler;
import com.agroflow.irrigation.platform.u202415551.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * @author Nickolas Ramirez
 */
@RestController
@RequestMapping(value = "/api/v1/supply-orders", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Supply Orders", description = "Supply order endpoints")
@RequiredArgsConstructor
public class SupplyOrdersController {

    private final SupplyOrderCommandService supplyOrderCommandService;

    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    @Operation(summary = "Register supply order", description = "Registers a supply order for a water station")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Supply order registered",
                    content = @Content(schema = @Schema(implementation = SupplyOrderResource.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "404", description = "Water station not found"),
            @ApiResponse(responseCode = "409", description = "Water station unavailable or concurrent modification"),
            @ApiResponse(responseCode = "422", description = "Unit mismatch or insufficient volume")
    })
    public ResponseEntity<?> registerSupplyOrder(@Valid @RequestBody RegisterSupplyOrderResource resource) {
        var command = RegisterSupplyOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = supplyOrderCommandService.handle(command);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, SupplyOrderResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.CREATED);
    }
}
