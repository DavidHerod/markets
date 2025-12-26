
package com.davidherod.markets.data.application;

import com.davidherod.markets.data.domain.model.Subscription;

public class SimpleJsonFeedProtocol implements MarketDataFeedService.FeedProtocol {
  @Override
  public String subscribe(Subscription s) {
    return """
            {"method": "SUBSCRIBE","params":[ "btcusdt@depth@100ms"],"id": 1}
        """.formatted(s.channel(), s.instrument().symbol());
  }

  @Override
  public String unsubscribe(Subscription s) {
    return """
        {"op":"unsubscribe","channel":"%s","symbol":"%s"}
        """.formatted(s.channel(), s.instrument().symbol());
  }
}
