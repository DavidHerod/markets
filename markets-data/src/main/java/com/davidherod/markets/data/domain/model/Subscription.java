package com.davidherod.markets.data.domain.model;

import java.util.Objects;

public final class Subscription {

  private final Channel channel;
  private final Instrument instrument;

  private Subscription(Channel channel, Instrument instrument) {
    this.channel = channel;
    this.instrument = instrument;
  }

  public static Subscription trades(Instrument instrument) {
    return new Subscription(Channel.TRADES, instrument);
  }

  public static Subscription orderBook(Instrument instrument) {
    return new Subscription(Channel.ORDER_BOOK, instrument);
  }

  public static Subscription ticker(Instrument instrument) {
    return new Subscription(Channel.TICKER, instrument);
  }

  public Channel channel() {
    return channel;
  }

  public Instrument instrument() {
    return instrument;
  }

  @Override
  public String toString() {
    return channel + ":" + instrument;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (!(o instanceof Subscription that))
      return false;
    return channel == that.channel && instrument.equals(that.instrument);
  }

  @Override
  public int hashCode() {
    return Objects.hash(channel, instrument);
  }
}
