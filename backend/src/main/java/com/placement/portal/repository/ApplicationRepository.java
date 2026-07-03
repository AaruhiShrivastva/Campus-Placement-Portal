package com.placement.portal.repository;

import com.placement.portal.entity.Application;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    boolean existsByStudentIdAndJobId(Long studentId, Long jobId);
    Page<Application> findByStudentId(Long studentId, Pageable pageable);
    Page<Application> findByJobCompanyId(Long companyId, Pageable pageable);
    Page<Application> findByJobId(Long jobId, Pageable pageable);
}
