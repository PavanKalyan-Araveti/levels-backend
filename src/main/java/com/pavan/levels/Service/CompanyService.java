package com.pavan.levels.Service;

import com.pavan.levels.entity.Company;
import com.pavan.levels.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private final CompanyRepository companyRepository;

    public Company createCompany(String name){
//        if(companyRepository.existsByName(name)){
//            throw new RuntimeException("Company already exists with name: "+ name);
//        }

        Company company = Company.builder()
                .name(name)
                .createdAt(LocalDateTime.now())
                .build();
        return companyRepository.save(company);
    }

    public List<Company> getAllCompanies(){
        return companyRepository.findAll();
    }

    public Company getCompanyById(Long id){
        return companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found with id: "+ id));
    }
}
