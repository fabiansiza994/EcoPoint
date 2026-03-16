package com.ecopoint.repository;

import com.ecopoint.entity.Badge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BadgeRepository extends JpaRepository<Badge,Long> {
    List<Badge> findByRequiredBottlesLessThanEqualAndActiveTrue(Integer totalBottles);

    List<Badge> findByActiveTrue();

    boolean existsByCode(String code);
    Optional<Badge> findFirstByRequiredBottlesGreaterThanAndActiveTrueOrderByRequiredBottlesAsc(Integer totalBottles);
}
