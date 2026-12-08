package com.example.coverage_check.policy.repository;

import com.example.coverage_check.policy.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRepository extends JpaRepository<Policy, Long> {
}
