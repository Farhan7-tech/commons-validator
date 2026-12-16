/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.apache.commons.validator;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Tests {@link GenericValidator#isCreditCard(String)}.
 */
class GenericValidatorGraveyardTest {

    // Javadoc of GenericValidator.isCreditCard: "@return true if the value is valid Credit Card Number."
    // 4111111111111111 is the well-known Visa test number and passes the Luhn check.
    @Test
    void testIsCreditCardReturnsTrueForValidVisaNumber() {
        assertTrue(GenericValidator.isCreditCard("4111111111111111"));
    }

    // Javadoc of GenericValidator.isCreditCard: "Checks if the field is a valid credit card number."
    // Non-numeric text is not a valid credit card number, so the result must be false.
    @Test
    void testIsCreditCardReturnsFalseForNonNumericText() {
        assertFalse(GenericValidator.isCreditCard("abcd"));
    }

    // Javadoc of GenericValidator.isInRange(long,long,long): "Checks if a value is within a range (min & max specified)"
    // and "@return true if the value is in the specified range." The range is [min, max], so value == min is in range.
    @Test
    void testIsInRangeLongAcceptsValueEqualToMin() {
        assertTrue(GenericValidator.isInRange(5L, 5L, 10L));
    }

    // Javadoc of GenericValidator.isInRange(long,long,long): "@return true if the value is in the specified range."
    // The range is [min, max], so value == max is in range.
    @Test
    void testIsInRangeLongAcceptsValueEqualToMax() {
        assertTrue(GenericValidator.isInRange(10L, 5L, 10L));
    }

    // Javadoc of GenericValidator.isInRange(long,long,long): "@return true if the value is in the specified range."
    // 4 is below min 5, so it is not in the range [5, 10].
    @Test
    void testIsInRangeLongRejectsValueBelowMin() {
        assertFalse(GenericValidator.isInRange(4L, 5L, 10L));
    }

    // Javadoc of GenericValidator.isInRange(long,long,long): "@return true if the value is in the specified range."
    // 11 is above max 10, so it is not in the range [5, 10].
    @Test
    void testIsInRangeLongRejectsValueAboveMax() {
        assertFalse(GenericValidator.isInRange(11L, 5L, 10L));
    }

    // Javadoc of GenericValidator.maxValue(double,double): "@return true if the value is <= the specified maximum."
    // Equality satisfies <=, so 10.0 against max 10.0 must be true.
    @Test
    void testMaxValueDoubleAcceptsValueEqualToMax() {
        assertTrue(GenericValidator.maxValue(10.0, 10.0));
    }

    // Javadoc of GenericValidator.maxValue(double,double): "Checks if the value is less than or equal to the max."
    // 10.5 is greater than max 10.0, so the result must be false.
    @Test
    void testMaxValueDoubleRejectsValueAboveMax() {
        assertFalse(GenericValidator.maxValue(10.5, 10.0));
    }

    // Javadoc of GenericValidator.minValue(double,double): "@return true if the value is >= the specified minimum."
    // Equality satisfies >=, so 5.0 against min 5.0 must be true.
    @Test
    void testMinValueDoubleAcceptsValueEqualToMin() {
        assertTrue(GenericValidator.minValue(5.0, 5.0));
    }

    // Javadoc of GenericValidator.minValue(double,double): "Checks if the value is greater than or equal to the min."
    // 5.5 is greater than min 5.0, so the result must be true.
    @Test
    void testMinValueDoubleAcceptsValueAboveMin() {
        assertTrue(GenericValidator.minValue(5.5, 5.0));
    }

    // Javadoc of GenericValidator.minValue(double,double): "@return true if the value is >= the specified minimum."
    // 4.9 is less than min 5.0, so the result must be false.
    @Test
    void testMinValueDoubleRejectsValueBelowMin() {
        assertFalse(GenericValidator.minValue(4.9, 5.0));
    }

    // Javadoc of GenericValidator.minValue(int,int): "@return true if the value is >= the specified minimum."
    // Equality satisfies >=, so 5 against min 5 must be true.
    @Test
    void testMinValueIntAcceptsValueEqualToMin() {
        assertTrue(GenericValidator.minValue(5, 5));
    }

    // Javadoc of GenericValidator.minValue(int,int): "Checks if the value is greater than or equal to the min."
    // 4 is less than min 5, so the result must be false.
    @Test
    void testMinValueIntRejectsValueBelowMin() {
        assertFalse(GenericValidator.minValue(4, 5));
    }
}
