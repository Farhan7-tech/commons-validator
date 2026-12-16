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

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

/**
 * Tests {@link ISINValidator} country-code checking.
 */
class ISINValidatorGraveyardTest {

    // Contract: ISINValidator Javadoc, getInstance(boolean): the flag says "whether to check the country-code prefix or not".
    // The valid country codes are the ISO 3166-1 alpha-2 codes plus the documented specials; AB is neither.
    // AB0000000005 has a correct check digit (the existing test treats AB0000000006 as the wrong-check-digit variant), so only the
    // country-code check can reject it.
    @Test
    void testUnassignedCountryCodeWithValidCheckDigitIsRejectedWhenCheckingCountryCode() {
        assertFalse(ISINValidator.getInstance(true).isValid("AB0000000005"));
    }
}
