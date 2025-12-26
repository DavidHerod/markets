package com.davidherod.markets.data.domain.orderbook;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.TreeMap;

public class TreeMapOrderBook implements OrderBook {

  public TreeMapOrderBook() {
  }

  @Override
  public DepthLevel[] getLevels() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getLevels'");
  }

  @Override
  public DepthLevel getMin() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getMin'");
  }

  @Override
  public DepthLevel getmax() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getmax'");
  }

  @Override
  public DepthLevel getBestBid() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getBestBid'");
  }

  @Override
  public DepthLevel getBestAsk() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getBestAsk'");
  }

  @Override
  public BigDecimal getMid() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getMid'");
  }

  @Override
  public void updateBid(long price, long qty, long updateId, Instant at) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'updateBid'");
  }

  @Override
  public void updateAsk(long price, long qty, long updateId, Instant at) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'updateAsk'");
  }

  @Override
  public OrderBookSnapshot snapshot() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'snapshot'");
  }

  @Override
  public OrderBookSnapshot snapshot(double percentBand, int depthLevels) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'snapshot'");
  }

  @Override
  public OrderBookSnapshot snapshot(BigDecimal maxPrice, BigDecimal minPrice, int depthLevels) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'snapshot'");
  }

}
