package com.ecopoint.entity;

import com.ecopoint.entity.enums.PointTransactionSource;
import com.ecopoint.entity.enums.PointTransactionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "point_transactions")
@Getter
@Setter
public class PointTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @Column(nullable = false)
    private Integer points;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PointTransactionType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PointTransactionSource source;

    @Column(length = 500)
    private String description;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bottle_deposit_id", unique = true)
    private BottleDeposit bottleDeposit;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public int getSignedPoints() {

        if (PointTransactionType.REDEEM.equals(this.type) ||
                PointTransactionType.PENALTY.equals(this.type)) {
            return -this.points;
        }

        return this.points;
    }
}