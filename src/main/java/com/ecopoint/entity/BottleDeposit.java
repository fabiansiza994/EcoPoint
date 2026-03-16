package com.ecopoint.entity;

import com.ecopoint.entity.enums.DepositStatus;
import com.ecopoint.entity.enums.MaterialType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "bottle_deposits")
@Getter
@Setter
public class BottleDeposit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DepositStatus status = DepositStatus.PENDING;

    @Column(nullable = false)
    private Integer bottleCount;

    @Column(nullable = false)
    private Integer pointsEarned;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MaterialType materialType;

    @Column(name = "anonymous_deposit", nullable = false)
    private Boolean anonymousDeposit = false;

    @Column(name = "device_id", nullable = false)
    private String deviceId;

    @Column(name = "deposit_date", nullable = false)
    private LocalDateTime depositDate = LocalDateTime.now();
}