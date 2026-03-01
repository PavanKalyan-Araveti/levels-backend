package com.pavan.levels.Service;

import com.pavan.levels.entity.Company;
import com.pavan.levels.entity.JobLevel;
import com.pavan.levels.repository.CompanyRepository;
import com.pavan.levels.repository.JobLevelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobLevelService {
    private final JobLevelRepository jobLevelRepository;
    private final CompanyRepository companyRepository;

    public JobLevel createJobLevel(Long companyId, String levelName){

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found with id: "+ companyId));

        if(jobLevelRepository.existsByCompanyIdAndLevelName(companyId, levelName)) {
            throw new RuntimeException("Job level already exists for this company");
        }
            JobLevel jobLevel = JobLevel.builder()
                    .levelName((levelName))
                    .company(company)
                    .build();
            return jobLevelRepository.save(jobLevel);
    }

    public List<JobLevel> getJobLevelByCompany(Long companyId){
        if(!companyRepository.existsById(companyId)){
            throw new RuntimeException("Company not found with id: "+companyId);
        }
        return jobLevelRepository.findByCompanyId(companyId);
    }
}
