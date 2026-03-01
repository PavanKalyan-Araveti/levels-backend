package com.pavan.levels.Service;

import com.pavan.levels.entity.Company;
import com.pavan.levels.entity.JobLevel;
import com.pavan.levels.entity.Salary;
import com.pavan.levels.entity.User;
import com.pavan.levels.repository.CompanyRepository;
import com.pavan.levels.repository.JobLevelRepository;
import com.pavan.levels.repository.SalaryRepository;
import com.pavan.levels.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SalaryService {

    private final SalaryRepository salaryRepository;
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final JobLevelRepository jobLevelRepository;

    public Salary createSalary(Long companyId,
                               Long jobLevelId,
                               Long userId,
                               BigDecimal baseSalary,
                               BigDecimal bonus,
                               String location){
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));


        JobLevel jobLevel = jobLevelRepository.findById(jobLevelId)
                .orElseThrow(() -> new RuntimeException("Job level not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Salary salary = Salary.builder()
                .company(company)
                .jobLevel(jobLevel)
                .submittedBy(user)
                .baseSalary(baseSalary)
                .bonus(bonus)
                .location(location)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        return salaryRepository.save(salary);
    }

    public Salary updateSalary(Long salaryId,
                               BigDecimal baseSalary,
                               BigDecimal bonus,
                               String location) {

        Salary salary = salaryRepository.findById(salaryId)
                .orElseThrow(() -> new RuntimeException("Salary not found"));

        salary.setBaseSalary(baseSalary);
        salary.setBonus(bonus);
        salary.setLocation(location);
        salary.setUpdatedAt(LocalDateTime.now());

        return salaryRepository.save(salary);
    }

    public List<Salary> getSalariesByCompany(Long companyId){
        if(!companyRepository.existsById(companyId)){
            throw new RuntimeException("Company not found");
        }
        return salaryRepository.findByCompany_Id(companyId);
    }

    public List<Salary> getSalariesByJobLevel(Long jobLevelId){
        if(!jobLevelRepository.existsById(jobLevelId)){
            throw new RuntimeException("Job level not found");
        }
        return salaryRepository.findByJobLevel_Id(jobLevelId);
    }

    public List<Salary> getSalariesByUser(Long userId){
        if(!userRepository.existsById(userId)){
            throw new RuntimeException("User not found");
        }
        return salaryRepository.findBySubmittedBy_Id(userId);
    }
}
