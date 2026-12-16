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

import java.math.BigDecimal;
import java.util.Locale;

import org.junit.jupiter.api.Test;

/**
 * Tests {@link PercentValidator} re-parsing for patterns with a prefix percent symbol.
 */
class PercentValidatorGraveyardTest {

    // Contract: the PercentValidator class Javadoc says it is "lenient about the presence of the percent symbol", and
    // parse(String, Format) "re-parses with a format" without the symbol when the first parse fails. With the prefix
    // pattern "%#,##0" the symbol sits at pattern index 0, so "12" (no symbol) must still be parsed as 12 percent = 0.12.
    @Test
    void testPrefixPercentPatternIsLenientWhenSymbolMissing() {
        final BigDecimal result = PercentValidator.getInstance().validate("12", "%#,##0", Locale.US);
        assertEquals(new BigDecimal("0.12"), result);
    }
}
