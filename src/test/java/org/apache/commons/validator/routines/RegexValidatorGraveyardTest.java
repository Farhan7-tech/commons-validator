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
 * Tests case sensitivity of {@link RegexValidator} constructed with {@code caseSensitive == true}.
 */
class RegexValidatorGraveyardTest {

    private static final String REGEX = "^([abc]*)(?:\\-)([DEF]*)(?:\\-)([123]*)$";

    // Javadoc of RegexValidator(String regex, boolean caseSensitive): "when true matching is case sensitive",
    // so uppercase "AAC" must not match [abc], while the correctly cased "aac" must match.
    @Test
    void testSingleRegexCaseSensitiveTrueRejectsWrongCase() {
        final RegexValidator validator = new RegexValidator(REGEX, true);
        assertFalse(validator.isValid("AAC-FDE-321"));
        assertTrue(validator.isValid("aac-FDE-321"));
    }

    // Javadoc of RegexValidator(String[] regexs, boolean caseSensitive): "when true matching is case sensitive",
    // so uppercase "AAC" must not match [abc].
    @Test
    void testArrayRegexCaseSensitiveTrueRejectsWrongCase() {
        final RegexValidator validator = new RegexValidator(new String[] {REGEX}, true);
        assertFalse(validator.isValid("AAC-FDE-321"));
    }
}
