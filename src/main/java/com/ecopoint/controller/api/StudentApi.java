package com.ecopoint.controller.api;

import com.ecopoint.entity.dto.StudentProfileDTO;
import com.ecopoint.entity.dto.StudentRankingDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

@Tag(name = "Estudiantes", description = "Consultas de perfil y ranking de estudiantes")
public interface StudentApi {

    @Operation(summary = "Consultar estado del modulo de estudiantes")
    @ApiResponse(responseCode = "200", description = "Modulo operativo")
    ResponseEntity<Map<String, Object>> status();

    @Operation(summary = "Obtener perfil de estudiante por identificacion")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfil encontrado",
                    content = @Content(schema = @Schema(implementation = StudentProfileDTO.class))),
            @ApiResponse(responseCode = "400", description = "Identificacion invalida")
    })
    ResponseEntity<StudentProfileDTO> identifyStudent(
            @Parameter(description = "Identificacion unica del estudiante", example = "10001234")
            String identification);

    @Operation(summary = "Consultar top de ranking de estudiantes")
    @ApiResponse(responseCode = "200", description = "Ranking obtenido")
    ResponseEntity<List<StudentRankingDTO>> getTopRanking();
}

