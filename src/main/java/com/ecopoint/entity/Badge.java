package com.ecopoint.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "badges")
@Getter
@Setter
public class Badge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(name = "image_base64", columnDefinition = "TEXT")
    private String imageBase64;

//    @Column(name = "image_url")
//    private String imageUrl;

    @Column(name = "required_bottles", nullable = false)
    private Integer requiredBottles;
}