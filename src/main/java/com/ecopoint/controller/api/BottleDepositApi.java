package com.ecopoint.controller.api;

import com.ecopoint.entity.dto.BottleDepositRequestDTO;
import com.ecopoint.entity.dto.BottleDepositResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.Map;

@Tag(name = "Depositos", description = "Registro de depositos de botellas")
public interface BottleDepositApi {

	@Operation(summary = "Consultar estado del modulo de depositos")
	@ApiResponse(responseCode = "200", description = "Modulo operativo")
	ResponseEntity<Map<String, Object>> status();

	@Operation(summary = "Registrar un deposito de botellas")
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "Deposito registrado",
					content = @Content(schema = @Schema(implementation = BottleDepositResponseDTO.class))),
			@ApiResponse(responseCode = "400", description = "Solicitud invalida"),
			@ApiResponse(responseCode = "429", description = "En cooldown de deposito")
	})
	ResponseEntity<BottleDepositResponseDTO> registerDeposit(BottleDepositRequestDTO requestDTO);
}

