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
package org.apache.commons.validator.routines;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Additional tests for {@link CreditCardValidator} constructor options.
 */
class CreditCardValidatorGraveyardTest {

    // Javadoc of CreditCardValidator.MASTERCARD_PRE_OCT2016: "Option specifying that Mastercard cards (pre Oct 2016 only) are allowed."
    // and of the constructor: "Constructs a new CreditCardValidator with the specified options."
    // A Luhn-valid 16-digit number with prefix 51 is such a card, so it must be accepted when only this option is set.
    @Test
    void testMastercardPreOct2016OptionAcceptsPreOct2016Mastercard() {
        assertTrue(new CreditCardValidator(CreditCardValidator.MASTERCARD_PRE_OCT2016).isValid("5105105105105100"));
    }
}
