package com.pavan.levels.repository;

import com.pavan.levels.entity.Salary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SalaryRepository extends JpaRepository<Salary, Long> {
    List<Salary> findByCompany_Id(Long companyId);
    List<Salary> findByJobLevel_Id(Long jobLevelId);
    List<Salary> findBySubmittedBy_Id(Long userId);

}
