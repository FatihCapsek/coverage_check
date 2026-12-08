package com.example.coverage_check.coverage.service;

import com.example.coverage_check.coverage.CoverageDecision;
import com.example.coverage_check.policy.DTO.PolicyStatus;
import com.example.coverage_check.policy.entity.Policy;
import com.example.coverage_check.policy.repository.ClaimRepository;
import com.example.coverage_check.coverage.RejectionReason;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CoverageServiceTest {

    @Mock
    ClaimRepository claimRepository;

    @InjectMocks
    CoverageService service;

    Policy policy;
    LocalDate date = LocalDate.of(2026, 6, 15);

    @BeforeEach
    void setUp() {
        policy = new Policy();
        policy.setId(1L);
        policy.setStatus(PolicyStatus.ACTIVE);
        policy.setStartDate(LocalDate.of(2026, 1, 1));
        policy.setEndDate(LocalDate.of(2026, 12, 31));
        policy.setAnnualLimit(new BigDecimal("10000"));
        policy.setCoPayRate(new BigDecimal("0.20"));
    }

    @Test
    void approvesWithCoPayDeducted_whenNoUsage() {
        usedAmount("0");

        CoverageDecision d = service.evaluate(policy, new BigDecimal("1000"), date);

        assertTrue(d.approved());
        assertAmount("800", d.coveredAmount());
        assertAmount("200", d.memberShare());
    }

    @Test
    void capsCoveredAmountAtRemainingLimit() {
        usedAmount("9500");

        CoverageDecision d = service.evaluate(policy, new BigDecimal("1000"), date);

        assertTrue(d.approved());
        assertAmount("500", d.coveredAmount());
        assertAmount("500", d.memberShare());
    }

    @Test
    void rejectsCancelledPolicy() {
        policy.setStatus(PolicyStatus.CANCELLED);

        CoverageDecision d = service.evaluate(policy, new BigDecimal("1000"), date);

        assertFalse(d.approved());
        assertEquals(RejectionReason.POLICY_NOT_ACTIVE, d.reason());
    }

    private void usedAmount(String amount) {
        when(claimRepository.sumCoveredAmount(eq(1L), any(), any()))
                .thenReturn(new BigDecimal(amount));
    }

    // 800 ile 800.00 equals'ta eşit sayılmaz, o yüzden compareTo
    private void assertAmount(String expected, BigDecimal actual) {
        assertEquals(0, new BigDecimal(expected).compareTo(actual),
                "beklenen " + expected + " ama " + actual);
    }
}