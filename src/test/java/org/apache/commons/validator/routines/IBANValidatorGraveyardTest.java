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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Tests the length boundary of {@link IBANValidator#setValidator(String, int, String)}.
 */
class IBANValidatorGraveyardTest {

    // Javadoc of IBANValidator.setValidator(String,int,String): "If the length is < 0, the validator is removed"
    // and the length "Must be >= 8 and <= 32", with "@throws IllegalArgumentException if there is a problem".
    // A length of 0 is not < 0, so it is not a removal; it is below 8 and must be rejected, leaving existing validators installed.
    @Test
    void testSetValidatorLengthZeroIsRejectedAndDoesNotRemove() {
        final IBANValidator validator = new IBANValidator();
        assertThrows(IllegalArgumentException.class, () -> validator.setValidator("GB", 0, "GB"));
        assertTrue(validator.hasValidator("GB"));
        assertTrue(validator.hasValidator("IM"));
    }

    // Javadoc of IBANValidator.setValidator(Validator): "@throws IllegalStateException if an attempt is made to modify the singleton validator."
    // The class Javadoc also says "The singleton default instance cannot be modified in this way."
    @Test
    void testSetValidatorOnSingletonThrowsIllegalStateException() {
        final IBANValidator singleton = IBANValidator.getInstance();
        final IBANValidator.Validator replacement = new IBANValidator.Validator("GB", 22, "GB\\d{20}");
        final IllegalStateException e = assertThrows(IllegalStateException.class, () -> singleton.setValidator(replacement));
        assertEquals("The singleton validator cannot be modified", e.getMessage());
    }

    // Javadoc of IBANValidator.setValidator(Validator): "@return The previous Validator, or null if there was none."
    // GB is installed by default, so replacing it must return that previous GB validator.
    @Test
    void testSetValidatorReturnsPreviousValidator() {
        final IBANValidator validator = new IBANValidator();
        final IBANValidator.Validator old = validator.getValidator("GB");
        assertNotNull(old);
        final IBANValidator.Validator prev = validator.setValidator(new IBANValidator.Validator("GB", 22, "GB\\d{20}"));
        assertSame(old, prev);
    }
}
