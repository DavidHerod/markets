package com.davidherod.markets.data.domain.orderbook;

import java.time.Instant;
import java.util.List;

import com.davidherod.markets.data.domain.model.Instrument;

public record OrderBookSnapshot(
    Instrument instrument,
    List<DepthLevel> depthLevels,
    long lastUpdateId,
    Instant lastUpdatedAt) {
}
