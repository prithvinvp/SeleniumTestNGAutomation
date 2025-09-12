package org.SeleniumAutomation.UI.utils;

import org.assertj.core.api.Assertions;

public class AssertionUtils {

    /**
     * method to verify the equal condition
     * @param actual - actual value
     * @param expected - expected value
     * @param message - message if it is equal or not
     */
    public static void verifyEquals(String actual, String expected, String message) {
        try {
            Assertions.assertThat(actual.toUpperCase()).as(message.toUpperCase()).isEqualTo(expected.toUpperCase());
            LogUtils.info(AssertionUtils.class, "✅ Assertion Passed: '" + actual + "' equals '" + expected + "'. " + message);
        } catch (AssertionError e) {
            LogUtils.error(AssertionUtils.class, "❌ Assertion Failed: " + e.getMessage(), e);
        }
    }

    /**
     * method to verify the not equal condition
     * @param actual - actual value
     * @param expected - expected value
     * @param message - message if it is equal or not
     */
    public static void verifyNotEquals(String actual, String expected, String message) {
        try {
            Assertions.assertThat(actual.toUpperCase()).as(message.toUpperCase()).isNotEqualTo(expected.toUpperCase());
            LogUtils.info(AssertionUtils.class,"✅ Assertion Passed: '" + actual + "' is not equals '" + expected + "'. " + message);

        } catch (AssertionError e) {
            LogUtils.error(AssertionUtils.class,"❌ Assertion Failed: " + e.getMessage(), e);
        }
    }
}
