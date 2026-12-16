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

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Tests the check digit boundary of {@link SedolCheckDigit}.
 */
class SedolCheckDigitGraveyardTest {

    /**
     * The check digit is chosen to make the weighted total, including the check digit, a multiple of 10 (Wikipedia -
     * SEDOL, Description), and the check digit position may hold any digit up to and including 9 (comment in
     * SedolCheckDigit#toInt: "the check digit is only allowed to reach 9"). For "0000099" the weights are
     * 1,3,1,7,3,9,1, so the body "000009" gives 9 * 9 = 81, and the check digit 9 brings the total to 90.
     */
    @Test
    void testCheckDigitNineAccepted() {
        assertTrue(SedolCheckDigit.SEDOL_CHECK_DIGIT.isValid("0000099"), "Check digit 9 should be valid");
    }

}
