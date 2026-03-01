package com.pavan.levels.Controller;

import com.pavan.levels.Service.SalaryService;
import com.pavan.levels.entity.Salary;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/salaries")
@RequiredArgsConstructor
public class SalaryController {
    private final SalaryService salaryService;

    @PostMapping
    public Salary createSalary(@RequestParam Long companyId,
                               @RequestParam Long jobLevelId,
                               @RequestParam Long userId,
                               @RequestParam BigDecimal baseSalary,
                               @RequestParam(required = false) BigDecimal bonus,
                               @RequestParam String location){
        return salaryService.createSalary(companyId,
                jobLevelId,
                userId,
                baseSalary,
                bonus,
                location);
    }

    @PutMapping("/{salaryId}")
    public Salary updateSalary(
            @PathVariable Long salaryId,
            @RequestParam BigDecimal baseSalary,
            @RequestParam(required = false) BigDecimal bonus,
            @RequestParam String location
    ) {
        return salaryService.updateSalary(
                salaryId,
                baseSalary,
                bonus,
                location
        );
    }

    @GetMapping("/company/{companyId}")
    public List<Salary> getByCompany(@PathVariable Long companyId){
        return salaryService.getSalariesByCompany(companyId);
    }

    @GetMapping("/job-level/{jobLeveId}")
    public List<Salary> getByJobLevel(@PathVariable Long jobLevelId){
        return salaryService.getSalariesByJobLevel(jobLevelId);
    }

    @GetMapping("/user/{userId}")
    public List<Salary> getByUser(@PathVariable Long userId){
        return salaryService.getSalariesByUser(userId);
    }
}
