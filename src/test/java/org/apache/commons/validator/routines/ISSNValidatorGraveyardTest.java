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

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Tests {@link ISSNValidator#extractFromEAN13(String)} length handling.
 */
class ISSNValidatorGraveyardTest {

    // Contract: ISSNValidator.extractFromEAN13 Javadoc requires "a 13 digit EAN-13 code with the '977' prefix",
    // so a 12 character input, even with the '977' prefix, must be rejected with IllegalArgumentException.
    @Test
    void testExtractFromEAN13RejectsWrongLengthWithIssnPrefix() {
        final ISSNValidator validator = ISSNValidator.getInstance();
        assertThrows(IllegalArgumentException.class, () -> validator.extractFromEAN13("977123456700"));
    }
}
