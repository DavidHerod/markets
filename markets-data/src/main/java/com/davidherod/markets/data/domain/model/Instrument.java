
package com.davidherod.markets.data.domain.model;

import java.util.Objects;

public final class Instrument {

  private final String symbol;

  private Instrument(String symbol) {
    if (symbol == null || symbol.isBlank()) {
      throw new IllegalArgumentException("Instrument symbol must not be blank");
    }
    this.symbol = symbol;
  }

  public static Instrument of(String symbol) {
    return new Instrument(symbol.toUpperCase());
  }

  public String symbol() {
    return symbol;
  }

  @Override
  public String toString() {
    return symbol;
  }

  @Override
  public boolean equals(Object o) {
    return (o instanceof Instrument other) && symbol.equals(other.symbol);
  }

  @Override
  public int hashCode() {
    return Objects.hash(symbol);
  }
}
