package com.placement.portal.repository;

import com.placement.portal.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByUserEmail(String email);
    Optional<Student> findByRollNumber(String rollNumber);
    boolean existsByRollNumber(String rollNumber);

    @Query("SELECT s FROM Student s JOIN s.user u WHERE " +
           "(:department IS NULL OR LOWER(s.department) LIKE LOWER(CONCAT('%', :department, '%'))) AND " +
           "(:minCgpa IS NULL OR s.cgpa >= :minCgpa) AND " +
           "(:graduationYear IS NULL OR s.graduationYear = :graduationYear) AND " +
           "(:name IS NULL OR LOWER(u.name) LIKE LOWER(CONCAT('%', :name, '%')))")
    Page<Student> findStudentsWithFilters(
            @Param("department") String department,
            @Param("minCgpa") Double minCgpa,
            @Param("graduationYear") Integer graduationYear,
            @Param("name") String name,
            Pageable pageable);
}
