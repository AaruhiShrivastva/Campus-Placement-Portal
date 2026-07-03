package com.placement.portal.repository;

import com.placement.portal.entity.Interview;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InterviewRepository extends JpaRepository<Interview, Long> {
    Page<Interview> findByApplicationStudentId(Long studentId, Pageable pageable);
    Page<Interview> findByRecruiterId(Long recruiterId, Pageable pageable);
    Page<Interview> findByApplicationJobCompanyId(Long companyId, Pageable pageable);
}
