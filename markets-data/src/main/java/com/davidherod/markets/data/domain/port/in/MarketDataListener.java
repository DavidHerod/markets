package com.davidherod.markets.data.domain.port.in;

public interface MarketDataListener {
  void onEvent(MarketDataEvent event);
}
