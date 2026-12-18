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
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Additional tests for {@link UrlValidator}.
 */
public class UrlValidatorGraveyardTest {

    // Javadoc of UrlValidator(String[], RegexValidator, long, DomainValidator): the schemes parameter is
    // "Ignored if the ALLOW_ALL_SCHEMES option is set", so a null element in it must never be dereferenced.
    @Test
    void testAllowAllSchemesIgnoresSchemesArrayWithNullElement() {
        final UrlValidator validator = new UrlValidator(new String[] { null }, null, UrlValidator.ALLOW_ALL_SCHEMES);
        assertTrue(validator.isValid("http://www.apache.org/"));
    }

    // Javadoc of UrlValidator.isValid(String): "A null value is considered invalid.", so the result is false
    // and no exception is thrown.
    @Test
    void testIsValidReturnsFalseForNull() {
        assertFalse(new UrlValidator().isValid(null));
    }
}
