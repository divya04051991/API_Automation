package com.ds.support;

import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {

	private Map<String, Object> scenarioContext;

	public ScenarioContext() {
		scenarioContext = new HashMap<String, Object>();
	}

	public void setContext(Object key, Object value) {
		scenarioContext.put(key.toString(), value);
	}

	public Object getContext(Object key) {
		return scenarioContext.get(key.toString());
	}

	public Boolean isContains(Object key) {
		return scenarioContext.containsKey(key.toString());
	}
}
