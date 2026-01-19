package com.google.leadicon;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RuleController {
	@Autowired
    private RuleService ruleService;

    @Autowired
    private RuleEvaluator ruleEvaluator;

    @PostMapping("/rules")
    public String addRules(@RequestBody RuleRequest request) {

        if (request.getRules() == null || request.getRules().isEmpty()) {
            return "Rule list cannot be empty";
        }

        ruleService.addRules(request.getRules());

        return "Rules added successfully";
    }

    @GetMapping("/rules")
    public List<String> getRules() {
        return ruleService.getRules();
    }

    @PostMapping("/evaluate")
    public List<Transaction> evaluateTransactions(@RequestBody EvaluateRequest request) {

        List<Transaction> result = new ArrayList<>();

        List<String> rules = ruleService.getRules();

        if (rules.isEmpty()) {
            return result;
        }

        for (Transaction transaction : request.getTransactions()) {

            for (String rule : rules) {

                boolean matched = ruleEvaluator.evaluateRule(rule, transaction);

                if (matched) {
                    result.add(transaction);
                    break;
                }
            }
        }

        return result;
    }
}