package com.example.coverage_check.policy.repository;

import com.example.coverage_check.policy.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface ClaimRepository extends JpaRepository<Claim, Long> {

    @Query("""
           SELECT COALESCE(SUM(c.coveredAmount), 0)
           FROM Claim c
           WHERE c.policy.id = :policyId
             AND c.date >= :from
             AND c.date < :to
           """)
    BigDecimal sumCoveredAmount(@Param("policyId") Long policyId,
                                @Param("from") LocalDate from,
                                @Param("to") LocalDate to);
}