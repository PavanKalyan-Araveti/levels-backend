package com.pavan.levels.Controller;

import com.pavan.levels.Service.JobLevelService;
import com.pavan.levels.entity.JobLevel;
import com.pavan.levels.repository.JobLevelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-levels")
@RequiredArgsConstructor
public class JobLevelController {

    private final JobLevelService jobLevelService;

    @PostMapping
    public JobLevel createJobLevel(@RequestParam Long companyId, @RequestParam String levelName){
        return jobLevelService.createJobLevel(companyId, levelName);
    }

    @GetMapping("/company/{CompanyId}")
    public List<JobLevel> getJobLevelsByCompanyId(@PathVariable Long companyId){
        return jobLevelService.getJobLevelByCompany(companyId);
    }
}
