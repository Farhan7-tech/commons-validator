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
 * CAS Number Check Digit tests for well-formed codes with a wrong check digit.
 */
class CASNumberCheckDigitGraveyardTest {

    // CASNumberCheckDigit Javadoc: water 7732-18-5 has checksum 5
    // (8x1 + 1x2 + 2x3 + 3x4 + 7x5 + 7x6 = 105; 105 mod 10 = 5), so check digit 4 is invalid.
    @Test
    void testIsValidRejectsWaterWithWrongCheckDigit() {
        assertFalse(CASNumberCheckDigit.getInstance().isValid("7732-18-4"));
    }

    // CASNumberCheckDigit Javadoc: the check digit is the weighted digit sum modulo 10.
    // For ethanol 64-17-x: 7x1 + 1x2 + 4x3 + 6x4 = 45; 45 mod 10 = 5, so check digit 6 is invalid.
    @Test
    void testIsValidRejectsEthanolWithWrongCheckDigit() {
        assertFalse(CASNumberCheckDigit.getInstance().isValid("64-17-6"));
    }
}
