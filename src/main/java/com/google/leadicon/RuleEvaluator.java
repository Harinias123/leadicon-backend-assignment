package com.google.leadicon;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.SimpleBindings;

import org.springframework.stereotype.Service;

@Service
public class RuleEvaluator {
	private ScriptEngine engine;

    public RuleEvaluator() {
    	ScriptEngineManager manager = new ScriptEngineManager();
        engine = manager.getEngineByName("graal.js");

        if (engine == null) {
            engine = manager.getEngineByName("JavaScript");
        }

        if (engine == null) {
            throw new RuntimeException("No JavaScript engine found");
        }
    }

    public boolean evaluateRule(String rule, Transaction transaction) {

        try {
            SimpleBindings bindings = new SimpleBindings();

            bindings.put("amount", transaction.getAmount());
            bindings.put("type", transaction.getType());
            bindings.put("category", transaction.getCategory());
            bindings.put("id", transaction.getId());

            Object result = engine.eval(rule, bindings);

            if (result instanceof Boolean) {
                return (Boolean) result;
            }

        } catch (Exception e) {
            System.out.println("Error evaluating rule: " + rule);
        }

        return false;
    }
}
