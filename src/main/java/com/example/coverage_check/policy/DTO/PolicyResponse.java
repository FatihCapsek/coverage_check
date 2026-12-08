package com.example.coverage_check.policy.DTO;

import com.example.coverage_check.coverage.CoverageDecision;
import com.example.coverage_check.policy.entity.Policy;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDate;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PolicyResponse(
        Long id,
        String policyNumber,
        PolicyStatus status,
        LocalDate startDate,
        LocalDate endDate,
        CoverageDecision decision) {

    // GET /policies/{id}: karar yok
    public static PolicyResponse from(Policy p) {
        return from(p, null);
    }

    // GET /policies/{id}/coverage: karar var
    public static PolicyResponse from(Policy p, CoverageDecision decision) {
        return new PolicyResponse(
                p.getId(), p.getPolicyNumber(), p.getStatus(),
                p.getStartDate(), p.getEndDate(), decision);
    }
}