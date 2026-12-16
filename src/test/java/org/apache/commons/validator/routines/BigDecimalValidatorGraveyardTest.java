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

import org.junit.jupiter.api.Test;

/**
 * Tests the space handling of {@link BigDecimalValidator#removeSymbol(String, char)}.
 */
class BigDecimalValidatorGraveyardTest {

    // Javadoc of removeSymbol: "Removes the given symbol, and any space characters adjacent to it" -
    // a space directly after the symbol is adjacent and must go along with it.
    @Test
    void testRemoveSymbolRemovesSpaceFollowingSymbol() {
        assertEquals("0", BigDecimalValidator.removeSymbol("$ 0", '$'));
    }

    // Javadoc of removeSymbol: only spaces adjacent to the symbol are removed, so a leading space
    // that does not border the symbol is kept (and must not cause an out-of-bounds read).
    @Test
    void testRemoveSymbolKeepsLeadingSpaceNotNextToSymbol() {
        assertEquals(" 0", BigDecimalValidator.removeSymbol(" 0", '$'));
    }

    // Javadoc of removeSymbol: only spaces adjacent to the symbol are removed, so a trailing space
    // that does not border the symbol is kept (and must not cause an out-of-bounds read).
    @Test
    void testRemoveSymbolKeepsTrailingSpaceNotNextToSymbol() {
        assertEquals("0 ", BigDecimalValidator.removeSymbol("0 ", '$'));
    }

    // Javadoc of isNextToSymbol: returns true only "if the character borders the symbol",
    // so a space between two non-symbol characters is kept.
    @Test
    void testRemoveSymbolKeepsSpaceNotAdjacentToSymbol() {
        assertEquals("0 0", BigDecimalValidator.removeSymbol("0 0", '$'));
    }
}
