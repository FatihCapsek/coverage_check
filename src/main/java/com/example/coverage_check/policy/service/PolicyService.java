package com.example.coverage_check.policy.service;

import com.example.coverage_check.policy.entity.Policy;
import com.example.coverage_check.policy.exception.PolicyNotFoundException;
import com.example.coverage_check.policy.repository.PolicyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class PolicyService {
    private final PolicyRepository policyRepository;

    public PolicyService(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    @Transactional(readOnly = true)
    public Policy findById(Long id) {
        return policyRepository.findById(id)
                .orElseThrow(() -> new PolicyNotFoundException(id));
    }

}
