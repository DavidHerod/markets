package com.davidherod.markets.data.domain.orderbook;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;

public class ArrayOrderBook implements OrderBook {

  private static final int STRIDE = 5;
  private static final int PRICE_TICK_OFF = 0;
  private static final int BID_QTY_OFF = 1;
  private static final int ASK_QTY_OFF = 2;
  private static final int UPDATE_ID_OFF = 3;
  private static final int TS_OFF = 4;
  private final BigDecimal maxPrice;
  private final BigDecimal minPrice;
  private final BigDecimal tickSize;
  private final BigDecimal stepSize;
  private final long[] orderBook;

  public ArrayOrderBook(BigDecimal maxPrice, BigDecimal minPrice, BigDecimal tickSize, BigDecimal stepSize) {
    this.maxPrice = maxPrice;
    this.minPrice = minPrice;
    this.tickSize = tickSize;
    this.stepSize = tickSize;
    this.orderBook = createBook(tickSize, maxPrice, minPrice);
  }

  @Override
  public void updateBid(BigDecimal price, BigDecimal bidQty, long updateId, Instant at) {
    update(price, bidQty, updateId, at, BID_QTY_OFF);
  }

  @Override
  public void updateAsk(BigDecimal price, BigDecimal askQty, long updateId, Instant at) {
    update(price, askQty, updateId, at, ASK_QTY_OFF);
  }

  @Override
  public DepthLevel[] getLevels() {
    DepthLevel[] depthLevels = new DepthLevel[orderBook.length / STRIDE];
    int j = 0;
    for (int i = 0; i < orderBook.length;) {
      depthLevels[j] = new DepthLevel(
          BigDecimal.valueOf(orderBook[i + PRICE_TICK_OFF]).multiply(tickSize),
          BigDecimal.valueOf(orderBook[i + BID_QTY_OFF]).multiply(stepSize),
          BigDecimal.valueOf(orderBook[i + ASK_QTY_OFF]).multiply(stepSize),
          orderBook[i + UPDATE_ID_OFF],
          Instant.ofEpochMilli(orderBook[i + TS_OFF]));
      i += STRIDE;
      j++;
    }
    return depthLevels;
  }

  @Override
  public DepthLevel getMin() {
    return new DepthLevel(
        BigDecimal.valueOf(orderBook[PRICE_TICK_OFF]).multiply(tickSize),
        BigDecimal.valueOf(orderBook[BID_QTY_OFF]).multiply(stepSize),
        BigDecimal.valueOf(orderBook[ASK_QTY_OFF]).multiply(stepSize),
        orderBook[UPDATE_ID_OFF],
        Instant.ofEpochMilli(orderBook[TS_OFF]));
  }

  @Override
  public DepthLevel getmax() {
    int l = orderBook.length - 1;
    return new DepthLevel(
        BigDecimal.valueOf(orderBook[l - STRIDE + PRICE_TICK_OFF]).multiply(tickSize),
        BigDecimal.valueOf(orderBook[l - STRIDE + BID_QTY_OFF]).multiply(stepSize),
        BigDecimal.valueOf(orderBook[l - STRIDE + ASK_QTY_OFF]).multiply(stepSize),
        orderBook[l - STRIDE + UPDATE_ID_OFF],
        Instant.ofEpochMilli(orderBook[l - STRIDE + TS_OFF]));
  }

  @Override
  public DepthLevel getBestBid() {
    throw new UnsupportedOperationException("Unimplemented method 'getBestBid'");
  }

  @Override
  public DepthLevel getBestAsk() {
    throw new UnsupportedOperationException("Unimplemented method 'getBestAsk'");
  }

  @Override
  public BigDecimal getMid() {
    return BigDecimal.valueOf(0.095);
  }

  @Override
  public OrderBookSnapshot snapshot() {
    throw new UnsupportedOperationException("Unimplemented method 'snapshot'");
  }

  @Override
  public OrderBookSnapshot snapshot(BigDecimal maxPrice, BigDecimal minPrice, int depthLevels) {
    throw new UnsupportedOperationException("Unimplemented method 'snapshot'");
  }

  @Override
  public OrderBookSnapshot snapshot(double percentBand, int depthLevels) {
    throw new UnsupportedOperationException("Unimplemented method 'snapshot'");
  }

  private long[] createBook(BigDecimal tickSize, BigDecimal maxPrice, BigDecimal minPrice) {
    long[] book = new long[((maxPrice
        .subtract(minPrice)
        .divide(tickSize).intValue()) * STRIDE) + STRIDE];

    int j = 0;
    for (int i = 0; i < book.length;) {
      book[j * STRIDE] = minPrice
          .add(tickSize.multiply(BigDecimal.valueOf(j)))
          .divide(tickSize)
          .longValue();
      System.out.println(book[j * STRIDE]);
      i += STRIDE;
      j++;
    }
    return book;
  }

  private void update(BigDecimal price, BigDecimal qty, long updateId, Instant at, int qtyStrideOff) {
    if (price.compareTo(minPrice) < 0) // todo: Max price
      return;

    long level = price
        .subtract(minPrice)
        .divide(tickSize, 0, RoundingMode.UNNECESSARY)
        .longValueExact();
    System.out.println(level);
    long base = level * STRIDE;

    if (base + TS_OFF >= orderBook.length)
      return; // or grow / ignore

    long priceTick = price
        .divide(tickSize, 0, RoundingMode.UNNECESSARY)
        .longValueExact();

    long qtyLot = qty
        .divide(stepSize, 0, RoundingMode.UNNECESSARY)
        .longValueExact();

    orderBook[(int) base + PRICE_TICK_OFF] = priceTick;
    orderBook[(int) base + qtyStrideOff] = qtyLot;
    orderBook[(int) base + UPDATE_ID_OFF] = updateId;
    orderBook[(int) base + TS_OFF] = at.toEpochMilli();

  }

  public static int getStride() {
    return STRIDE;
  }

  public static int getPriceTickOff() {
    return PRICE_TICK_OFF;
  }

  public static int getBidQtyOff() {
    return BID_QTY_OFF;
  }

  public static int getAskQtyOff() {
    return ASK_QTY_OFF;
  }

  public static int getUpdateIdOff() {
    return UPDATE_ID_OFF;
  }

  public static int getTsOff() {
    return TS_OFF;
  }

  public BigDecimal getMaxPrice() {
    return maxPrice;
  }

  public BigDecimal getMinPrice() {
    return minPrice;
  }

  @Override
  public BigDecimal getTickSize() {
    return tickSize;
  }

  public BigDecimal getStepSize() {
    return stepSize;
  }

  public long[] getOrderBook() {
    return orderBook;
  }

}
