package com.example.coverage_check.policy.exception;

public class PolicyNotFoundException extends RuntimeException {

    public PolicyNotFoundException(Long id) {
        super("Policy not found: " + id);
    }
}