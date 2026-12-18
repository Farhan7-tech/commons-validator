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
package org.apache.commons.validator.routines.checkdigit;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

/**
 * EC Number Check Digit additional tests.
 */
class ECNumberCheckDigitGraveyardTest {

    // Contract: the class Javadoc says the check digit is modulus 11 with digits weighted by position
    // from left to right, and the GROUP Javadoc gives dexamethasone as 200-003-9 (2*1 + 3*6 = 20, 20 % 11 = 9).
    // 200-003-8 is well-formed but carries the wrong check digit, so it must be rejected.
    @Test
    void testIsValidRejectsWellFormedCodeWithWrongCheckDigit() {
        assertFalse(ECNumberCheckDigit.getInstance().isValid("200-003-8"));
    }
}
