package com.example.coverage_check.policy.controller;

import com.example.coverage_check.policy.entity.PolicyResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/policy")
public class PolicyServiceController {


    @GetMapping()
    public PolicyResponse getPolicyCoverage(int id) {
        return new PolicyResponse();
    }

}
