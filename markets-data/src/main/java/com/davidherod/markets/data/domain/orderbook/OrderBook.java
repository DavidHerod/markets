package com.davidherod.markets.data.domain.orderbook;

import java.math.BigDecimal;
import java.time.Instant;

public interface OrderBook {

  DepthLevel[] getLevels();

  DepthLevel getMin();

  DepthLevel getmax();

  DepthLevel getBestBid();

  DepthLevel getBestAsk();

  BigDecimal getTickSize();

  BigDecimal getMid();

  void updateBid(BigDecimal price, BigDecimal bidQty, long updateId, Instant at);

  void updateAsk(BigDecimal price, BigDecimal askQty, long updateId, Instant at);

  OrderBookSnapshot snapshot();

  OrderBookSnapshot snapshot(double percentBand, int depthLevels);

  OrderBookSnapshot snapshot(BigDecimal maxPrice, BigDecimal minPrice, int depthLevels);
}
