package com.example.coverage_check.policy.entity;

import com.example.coverage_check.policy.DTO.PolicyStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String policyNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    private Member member;

    @Enumerated(EnumType.STRING)
    private PolicyStatus status;

    private LocalDate startDate;
    private LocalDate endDate;

    private BigDecimal annualLimit;
    private BigDecimal coPayRate;   // 0.20 = %20

    public boolean isActiveOn(LocalDate date) {
        return status == PolicyStatus.ACTIVE
                && !date.isBefore(startDate)
                && !date.isAfter(endDate);
    }
}