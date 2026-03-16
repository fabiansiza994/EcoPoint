package com.ecopoint.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "badges")
@Getter
@Setter
@Schema(description = "Insignia que se desbloquea por cantidad de botellas recicladas")
public class Badge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador interno", example = "1")
    private Long id;

    @Column(nullable = false, unique = true)
    @Schema(description = "Codigo unico de la insignia", example = "RECICLADOR_BRONCE")
    private String code;

    @Column(nullable = false)
    @Schema(description = "Nombre de la insignia", example = "Reciclador Bronce")
    private String name;

    @Column(length = 500)
    @Schema(description = "Descripcion de la insignia", example = "Premia al estudiante que recicla 50 botellas")
    private String description;

    @Column(nullable = false)
    @Schema(description = "Indica si la insignia esta activa", example = "true")
    private Boolean active = true;

    @Column(name = "image_base64", columnDefinition = "TEXT")
    @Schema(description = "Imagen codificada en Base64")
    private String imageBase64;

//    @Column(name = "image_url")
//    private String imageUrl;

    @Column(name = "required_bottles", nullable = false)
    @Schema(description = "Cantidad de botellas necesarias para obtener la insignia", example = "50")
    private Integer requiredBottles;
}