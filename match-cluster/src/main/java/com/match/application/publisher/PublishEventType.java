// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package com.match.application.publisher;

/**
 * Event type constants for publisher ring buffer.
 * Using int constants instead of enum for zero-allocation dispatch.
 */
public final class PublishEventType {
    public static final int TRADE_EXECUTION = 0;
    public static final int ORDER_BOOK_UPDATE = 1;
    public static final int ORDER_STATUS_UPDATE = 2;

    private PublishEventType() {} // Constants only
}
