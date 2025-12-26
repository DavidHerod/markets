package com.davidherod.markets.data.domain.port.in;

import com.davidherod.markets.data.domain.model.Subscription;

public interface MarketDataFeed {

  void connect();

  void disconnect();

  void subscribe(Subscription subscription);

  void unsubscribe(Subscription subscription);

  void registerListener(MarketDataListener listener);

  void unregisterListener(MarketDataListener listener);
}
