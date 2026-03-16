package com.ecopoint.repository;

import com.ecopoint.entity.Student;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByIdentification(String identification);
    @Query("SELECT s FROM Student s WHERE s.active = true ORDER BY s.totalPoints DESC, s.totalBottles DESC")
    List<Student> findTopRankingStudents(Pageable pageable);
}
