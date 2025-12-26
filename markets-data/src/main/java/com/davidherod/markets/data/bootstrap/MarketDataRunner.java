
package com.davidherod.markets.data.bootstrap;

import com.davidherod.markets.data.domain.model.Instrument;
import com.davidherod.markets.data.domain.model.Subscription;
import com.davidherod.markets.data.domain.port.in.MarketDataFeed;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class MarketDataRunner {

  private static final Logger log = LoggerFactory.getLogger(MarketDataRunner.class);

  private final MarketDataFeed feed;

  public MarketDataRunner(MarketDataFeed feed) {
    this.feed = feed;
  }

  @PostConstruct
  public void start() {
    log.info("Starting market data feed");

    feed.registerListener(event -> {

      log.info(event.toString());
      // route events to Kafka, in-memory book, etc.
      log.debug("MD event: {}", event);
    });

    feed.connect();

    feed.subscribe(Subscription.trades(Instrument.of("BTC-USD")));
    feed.subscribe(Subscription.orderBook(Instrument.of("BTC-USD")));
  }

  @PreDestroy
  public void stop() {
    log.info("Stopping market data feed");
    feed.disconnect();
  }
}
