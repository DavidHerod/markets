package com.davidherod.markets.data.config;

import com.davidherod.markets.data.adapter.ws.SpringWebSocketTransport;
import com.davidherod.markets.data.application.MarketDataFeedService;
import com.davidherod.markets.data.application.SimpleJsonFeedProtocol;
import com.davidherod.markets.data.domain.port.in.MarketDataFeed;
import com.davidherod.markets.data.domain.port.out.DataFeedTransport;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MarketDataConfig {

  @Bean
  public DataFeedTransport dataFeedTransport() {
    return new SpringWebSocketTransport(
        "wss://fstream.binance.com/stream?streams=btcusdt@depth",
        1000,
        256 * 1024);
  }

  @Bean
  public MarketDataFeed marketDataFeed(DataFeedTransport transport) {
    return new MarketDataFeedService(transport, new SimpleJsonFeedProtocol());
  }
}
