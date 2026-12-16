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

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Additional IBAN Check Digit tests.
 */
class IBANCheckDigitGraveyardTest {

    // Contract: IBANCheckDigit.calculate Javadoc declares "@throws CheckDigitException if an error
    // occurs calculating the check digit for the specified code"; the IBAN specification (Wikipedia,
    // "International Bank Account Number") permits only the digits 0-9 and Latin letters A-Z,
    // so a '+' must be rejected with an exception rather than yielding a check digit.
    @Test
    void calculateRejectsNonAlphanumericCharacter() {
        assertThrows(CheckDigitException.class, () -> IBANCheckDigit.IBAN_CHECK_DIGIT.calculate("GB00NWBK6016133192681+"));
    }
}
