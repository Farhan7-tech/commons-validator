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

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Additional tests for the CreditCardValidator class.
 *
 * @deprecated this test can be removed when the deprecated class is removed
 */
@Deprecated
class CreditCardValidatorGraveyardTest {

    // Payment card numbers are composed of 8 to 19 digits (Payment card number, Structure section),
    // and EMV requires acceptance of a 19-digit Visa card (IIN section). A Luhn-valid 19-digit number
    // is therefore within the accepted range and must reach the card types added through
    // CreditCardValidator#addAllowedCardType ("Adds an allowed CreditCardType that participates in
    // the card validation algorithm"). "0004417123456789113" is a valid Visa number padded with
    // leading zeros, which do not change the Luhn sum.
    @Test
    void testNineteenDigitLuhnValidNumberAcceptedByCustomType() {
        final CreditCardValidator validator = new CreditCardValidator(CreditCardValidator.NONE);
        validator.addAllowedCardType(card -> card.length() == 19);
        assertTrue(validator.isValid("0004417123456789113"));
    }
}
