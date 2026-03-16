package com.ecopoint.repository;

import com.ecopoint.entity.Badge;
import com.ecopoint.entity.Student;
import com.ecopoint.entity.StudentBadge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentBadgeRepository extends JpaRepository<StudentBadge,Long> {
    boolean existsByStudentAndBadge(Student student, Badge badge);

    List<StudentBadge> findByStudent(Student student);
}
