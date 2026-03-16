package com.ecopoint.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "students")
@Getter
@Setter
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String identification;

    @Column(nullable = false)
    private String major;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(nullable = false)
    private Integer totalPoints = 0;

    @Column(nullable = false)
    private Integer totalBottles = 0;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public void addPoints(int points) {
        if (points < 0) {
            throw new IllegalArgumentException("Points must be positive");
        }
        this.totalPoints += points;
    }

    public void subtractPoints(int points) {
        if (points < 0) {
            throw new IllegalArgumentException("Points must be positive");
        }

        if (this.totalPoints < points) {
            throw new IllegalArgumentException("Insufficient points");
        }

        this.totalPoints -= points;
    }

    public void addBottles(int bottles) {
        if (bottles < 0) {
            throw new IllegalArgumentException("Bottle count must be positive");
        }

        this.totalBottles += bottles;
    }

    public void applyTransaction(PointTransaction transaction) {

        int signedPoints = transaction.getSignedPoints();

        if (signedPoints >= 0) {
            addPoints(signedPoints);
        } else {
            subtractPoints(Math.abs(signedPoints));
        }
    }
}