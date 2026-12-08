package com.example.coverage_check.policy.entity;

import java.time.LocalDate;

public class PolicyResponse {
    private Long id;
    private String policyNumber;
    private PolicyStatus status;
    private LocalDate startDate;
    private LocalDate endDate;

    public static PolicyResponse from(Policy p) {
        PolicyResponse r = new PolicyResponse();
        r.id = p.getId();
        r.policyNumber = p.getPolicyNumber();
        r.status = p.getStatus();
        r.startDate = p.getStartDate();
        r.endDate = p.getEndDate();
        return r;
    }
}