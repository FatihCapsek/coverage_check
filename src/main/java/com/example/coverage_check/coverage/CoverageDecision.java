package com.example.coverage_check.coverage;

import java.math.BigDecimal;

public record CoverageDecision(
                               boolean approved,
                               BigDecimal coveredAmount,
                               BigDecimal memberShare,
                               RejectionReason reason) {

    public static CoverageDecision approve(BigDecimal coveredAmount, BigDecimal memberShare) {
        return new CoverageDecision(true, coveredAmount, memberShare, null);
    }

    public static CoverageDecision reject(RejectionReason reason) {
        return new CoverageDecision(false, BigDecimal.ZERO, BigDecimal.ZERO, reason);
    }
}
