package com.ds.support;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import io.cucumber.java.Scenario;

public class BasePage {
	public static SoftAssert softAssert = new SoftAssert();
	public static Scenario scenario;

	public void verifyTrue(boolean condition, String msg) {
		Assert.assertTrue(condition, msg);
	}

	public void verifyEquals(String actual, String expected, String... msg) {
		String message = msg.length > 0 ? msg[0] : "";
		String string1 = (actual != null) ? actual : "";
		String string2 = (expected != null) ? expected : "";
		softAssert.assertEquals(string1, string2, message);
	}

	public void verifyEquals(int actual, int expected, String... msg) {
		String message = msg.length > 0 ? msg[0] : "";
		softAssert.assertEquals(expected, actual, message);
	}

	public void verifyFalse(boolean condition, String msg) {
		softAssert.assertFalse(condition, msg);
	}

	public void assertTrue(boolean condition, String msg) {
		Assert.assertTrue(condition, msg);
	}

	public void assertEquals(String actual, String expected, String... msg) {
		String message = msg.length > 0 ? msg[0] : "";
		String string1 = (actual != null) ? actual : "";
		String string2 = (expected != null) ? expected : "";
		Assert.assertEquals(string1, string2, message);
	}

	public void assertEquals(int actual, int expected, String... msg) {
		String message = msg.length > 0 ? msg[0] : "";
		Assert.assertEquals(expected, actual, message);
	}

	public void assertFalse(boolean condition, String msg) {
		Assert.assertFalse(condition, msg);
	}

	public boolean compareHashMapVal(HashMap<String, String> actual, HashMap<String, String> expected) {
		Boolean flag = true;
		if (actual.size() == expected.size()) {
			for (Map.Entry<String, String> entry : expected.entrySet()) {
				String expectedKey = entry.getKey();
				String expectedVal = entry.getValue();
				if (actual.containsKey(expectedKey)) {
					if (!actual.get(expectedKey).equalsIgnoreCase(expectedVal)) {
						flag = false;
					}
				} else {
					flag = false;
				}
			}
		} else {
			flag = false;
		}
		return flag;
	}

	public boolean compareNestedHashMapVal(HashMap<String, HashMap<String, String>> actual,
			HashMap<String, HashMap<String, String>> expected) {
		Boolean flag = true;
		if (actual.size() == expected.size()) {
			for (Map.Entry<String, HashMap<String, String>> expectedEntry : expected.entrySet()) {
				String expectedKey = expectedEntry.getKey();
				if (actual.containsKey(expectedKey)) {
					HashMap<String, String> expectedInnerMap = expected.get(expectedKey);
					HashMap<String, String> actualInnerMap = actual.get(expectedKey);
					if (actualInnerMap.equals(expectedInnerMap)) {
						flag = true;
					} else {
						flag = false;
					}
				} else {
					flag = false;
				}
			}
		}
		return flag;
	}
}
