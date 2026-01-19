package com.google.leadicon;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;



@Service
public class RuleService {


	    private List<String> rules = new ArrayList<>();

	    public void addRules(List<String> newRules) {
	        rules.clear();
	        rules.addAll(newRules);
	    }

	    public List<String> getRules() {
	        return rules;
	    }
	}

