package com.davidherod.markets.data.domain.orderbook;

import java.math.BigDecimal;
import java.time.Instant;

public record DepthLevel(BigDecimal level, BigDecimal bidQty, BigDecimal askQty, long updateId, Instant timestamp) {
}
