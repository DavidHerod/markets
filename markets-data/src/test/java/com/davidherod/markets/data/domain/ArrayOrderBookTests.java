package com.davidherod.markets.data.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Random;

import org.junit.jupiter.api.Test;

import com.davidherod.markets.data.domain.orderbook.ArrayOrderBook;
import com.davidherod.markets.data.domain.orderbook.DepthLevel;
import com.davidherod.markets.data.domain.orderbook.OrderBook;

public class ArrayOrderBookTests {

  @Test
  void decimalOrderBookTest() {
    OrderBook orderBook = new ArrayOrderBook(
        BigDecimal.valueOf(0.100),
        BigDecimal.valueOf(0.090),
        BigDecimal.valueOf(0.001),
        BigDecimal.valueOf(0.0001));

    // loadBook(orderBook);

    for (DepthLevel level : orderBook.getLevels()) {
      System.out.println(level);
    }

  }

  @Test
  void integer_orderbook_test() {
    OrderBook orderBook = new ArrayOrderBook(
        BigDecimal.valueOf(89000.00),
        BigDecimal.valueOf(88999.00),
        BigDecimal.valueOf(0.1),
        BigDecimal.valueOf(0.0001));

    // loadBook(orderBook);
    assertEquals(11, orderBook.getLevels().length);

    for (DepthLevel level : orderBook.getLevels()) {
      System.out.println(level);
    }

  }

  private void loadBook(OrderBook orderBook) {
    Random rnd = new Random();
    Instant at = Instant.parse("2025-01-01T00:00:00Z");
    BigDecimal midPrice = orderBook.getMid();
    int total = orderBook.getLevels().length;
    int sideDepth = total / 2;
    long updateId = 1L;

    for (int i = 0; i < sideDepth; i++) {

      orderBook.updateBid(
          midPrice.subtract(orderBook.getTickSize().multiply(BigDecimal.valueOf(i))),
          BigDecimal.valueOf(1 + rnd.nextInt(10)),
          updateId++,
          at);
    }
    for (int i = 0; i < sideDepth; i++) {
      orderBook.updateAsk(
          midPrice.add(orderBook.getTickSize().multiply(BigDecimal.valueOf(i))),
          BigDecimal.valueOf(rnd.nextInt(10)),
          updateId++,
          at);
    }
  }

}
