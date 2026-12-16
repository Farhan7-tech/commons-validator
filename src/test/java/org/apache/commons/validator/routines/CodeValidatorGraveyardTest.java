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

import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

/**
 * Additional boundary tests for {@link CodeValidator}.
 */
class CodeValidatorGraveyardTest {

    // Contract: getMaxLength Javadoc: "Optional, if less than zero the maximum length will not be checked."
    // A maximum of 0 is not less than zero, so it is enforced and any non-empty code is too long.
    @Test
    void testValidateRejectsNonEmptyCodeWhenMaxLengthIsZero() {
        final CodeValidator validator = new CodeValidator((String) null, 0, 0, null);
        assertNull(validator.validate("A"));
    }
}
