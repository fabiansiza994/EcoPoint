package com.ecopoint.repository;

import com.ecopoint.entity.BottleDeposit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BottleDepositRepository extends JpaRepository<BottleDeposit,Long> {
    Optional<BottleDeposit> findTopByDeviceIdOrderByDepositDateDesc(String deviceId);
}
