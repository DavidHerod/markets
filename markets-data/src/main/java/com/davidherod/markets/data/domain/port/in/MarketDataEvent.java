package com.davidherod.markets.data.domain.port.in;

import java.time.Instant;

public sealed interface MarketDataEvent permits MarketDataEvent.Raw, MarketDataEvent.State, MarketDataEvent.Error {

  record Raw(String payload, Instant receivedAt) implements MarketDataEvent {
  }

  record State(Type type, Instant at) implements MarketDataEvent {
    public enum Type {
      CONNECTING, CONNECTED, DISCONNECTED
    }
  }

  record Error(Throwable error, Instant at) implements MarketDataEvent {
  }
}
