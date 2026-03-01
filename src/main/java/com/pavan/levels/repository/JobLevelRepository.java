package com.pavan.levels.repository;

import com.pavan.levels.entity.JobLevel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobLevelRepository extends JpaRepository<JobLevel, Long> {
    List<JobLevel> findByCompanyId(Long companyId);
    boolean existsByCompanyIdAndLevelName(Long companyId, String levelName);
}
