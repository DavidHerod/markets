package com.davidherod.markets.data.domain.port.out;

public interface DataFeedTransport {

  void open();

  void close();

  void sendText(String text);

  void setInboundHandler(InboundHandler handler);

  interface InboundHandler {
    void onText(String payload);

    void onState(TransportState state);

    void onError(Throwable error);
  }
}
