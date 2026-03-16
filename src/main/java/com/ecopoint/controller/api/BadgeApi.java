package com.ecopoint.controller.api;

import com.ecopoint.entity.Badge;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@Tag(name = "Badges", description = "Operaciones para gestionar insignias")
public interface BadgeApi {

    @Operation(summary = "Consultar estado del modulo de insignias")
    @ApiResponse(responseCode = "200", description = "Modulo operativo")
    ResponseEntity<Map<String, Object>> status();

    @Operation(summary = "Listar insignias de un estudiante por identificacion")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Insignias obtenidas",
                    content = @Content(schema = @Schema(implementation = Badge.class))),
            @ApiResponse(responseCode = "400", description = "Parametro invalido")
    })
    List<Badge> getStudentBadges(
            @Parameter(description = "Identificacion unica del estudiante", example = "10001234")
            String identification);

    @Operation(summary = "Listar insignias disponibles")
    @ApiResponse(responseCode = "200", description = "Listado de insignias disponibles")
    List<Badge> getAvailableBadges();

    @Operation(summary = "Crear una nueva insignia")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Insignia creada"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos"),
            @ApiResponse(responseCode = "401", description = "API key invalida")
    })
    ResponseEntity<Badge> createBadge(
            @Parameter(description = "Codigo unico de la insignia", example = "RECICLADOR_BRONCE")
            String code,
            @Parameter(description = "Nombre visible de la insignia", example = "Reciclador Bronce")
            String name,
            @Parameter(description = "Descripcion opcional de la insignia")
            String description,
            @Parameter(description = "Botellas requeridas para desbloquear", example = "50")
            Integer requiredBottles,
            @Parameter(description = "Imagen de la insignia")
            MultipartFile image);
}

