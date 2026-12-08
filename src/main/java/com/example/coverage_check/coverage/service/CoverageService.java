package com.example.coverage_check.coverage.service;

import com.example.coverage_check.coverage.CoverageDecision;
import com.example.coverage_check.coverage.RejectionReason;
import com.example.coverage_check.policy.entity.Policy;
import com.example.coverage_check.policy.repository.ClaimRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Service
public class CoverageService {

    private final ClaimRepository claimRepository;

    public CoverageService(ClaimRepository claimRepository) {
        this.claimRepository = claimRepository;
    }

    public CoverageDecision evaluate(Policy policy, BigDecimal amount, LocalDate date) {
        if (!policy.isActiveOn(date)) {
            return CoverageDecision.reject(RejectionReason.POLICY_NOT_ACTIVE);
        }

        LocalDate from = LocalDate.of(date.getYear(), 1, 1);
        LocalDate to = from.plusYears(1);
        BigDecimal used = claimRepository.sumCoveredAmount(policy.getId(), from, to);

        BigDecimal remaining = policy.getAnnualLimit().subtract(used);
        if (remaining.signum() <= 0) {
            return CoverageDecision.reject(RejectionReason.LIMIT_EXCEEDED);
        }

        BigDecimal insurerShare = amount
                .multiply(BigDecimal.ONE.subtract(policy.getCoPayRate()))
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal covered = insurerShare.min(remaining);
        BigDecimal memberShare = amount.subtract(covered);

        return CoverageDecision.approve(covered, memberShare);
    }
}