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
 * Additional tests for InetAddressValidator IPv6 validation.
 */
class InetAddressValidatorGraveyardTest {

    private final InetAddressValidator validator = new InetAddressValidator();

    // RFC 4291 section 2.3: "ipv6-address/prefix-length"; a prefix length is a number of bits (0..128),
    // so the maximum 128 is valid (see also "::/128" in the IPv6 address wiki page).
    @Test
    void testPrefixLength128IsValid() {
        assertTrue(validator.isValidInet6Address("::1/128"));
    }

    // RFC 4291 section 2.3: "ipv6-address/prefix-length"; a prefix length of 0 bits is a valid length.
    @Test
    void testPrefixLengthZeroIsValid() {
        assertTrue(validator.isValidInet6Address("::1/0"));
    }

    // RFC 4291 section 2.3 allows a single "ipv6-address/prefix-length"; the validator source states
    // "can only have one prefix specifier", so two prefixes must be rejected.
    @Test
    void testMultiplePrefixSpecifiersAreInvalid() {
        assertFalse(validator.isValidInet6Address("::1/64/64"));
    }

    // RFC 4291 section 2.2: groups are "four hexadecimal digits of the eight 16-bit pieces"; blank groups
    // between single colons are not hex groups and only "::" may stand for omitted zero groups.
    @Test
    void testConsecutiveBlankGroupsWithoutCompressionAreInvalid() {
        assertFalse(validator.isValidInet6Address("1: : :2:3:4:5:6"));
    }
}
