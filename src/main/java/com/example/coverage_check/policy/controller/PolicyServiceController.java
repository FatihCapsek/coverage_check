package com.example.coverage_check.policy.controller;

import com.example.coverage_check.coverage.CoverageDecision;
import com.example.coverage_check.coverage.service.CoverageService;
import com.example.coverage_check.policy.DTO.PolicyResponse;
import com.example.coverage_check.policy.entity.Policy;
import com.example.coverage_check.policy.service.PolicyService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
@RequestMapping("/policy")
public class PolicyServiceController {


    private final PolicyService policyService;
    private final CoverageService coverageService;

    public PolicyServiceController(PolicyService policyService, CoverageService coverageService) {
        this.policyService = policyService;
        this.coverageService = coverageService;
    }

    @GetMapping("/{id}/coverage")
    public PolicyResponse getPolicyCoverage(
            @PathVariable Long id,
            @RequestParam BigDecimal amount,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        Policy policy = policyService.findById(id);
        LocalDate checkDate = (date != null) ? date : LocalDate.now();

        CoverageDecision decision = coverageService.evaluate(policy, amount, checkDate);
        return PolicyResponse.from(policy, decision);
    }
}
