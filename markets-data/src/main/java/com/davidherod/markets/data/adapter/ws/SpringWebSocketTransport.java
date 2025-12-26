
package com.davidherod.markets.data.adapter.ws;

import com.davidherod.markets.data.domain.port.out.DataFeedTransport;
import com.davidherod.markets.data.domain.port.out.TransportState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketHttpHeaders;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.client.WebSocketClient;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.handler.ConcurrentWebSocketSessionDecorator;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.net.URI;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;

public class SpringWebSocketTransport extends TextWebSocketHandler implements DataFeedTransport {

  private static final Logger log = LoggerFactory.getLogger(SpringWebSocketTransport.class);

  private final URI uri;
  private final WebSocketClient client;

  private final int sendTimeLimitMs;
  private final int sendBufferBytes;

  private final AtomicReference<WebSocketSession> sessionRef = new AtomicReference<>();
  private volatile InboundHandler inbound;

  public SpringWebSocketTransport(String url, int sendTimeLimitMs, int sendBufferBytes) {
    this.uri = URI.create(url);
    this.client = new StandardWebSocketClient();
    this.sendTimeLimitMs = sendTimeLimitMs;
    this.sendBufferBytes = sendBufferBytes;
  }

  @Override
  public void setInboundHandler(InboundHandler handler) {
    this.inbound = handler;
  }

  @Override
  public void open() {
    InboundHandler h = requireInbound();
    h.onState(TransportState.CONNECTING);

    try {
      WebSocketSession raw = client.execute(this, new WebSocketHttpHeaders(), uri).get();

      WebSocketSession decorated = new ConcurrentWebSocketSessionDecorator(raw, sendTimeLimitMs, sendBufferBytes);

      sessionRef.set(decorated);

      h.onState(TransportState.CONNECTED);
      log.info("WS connected: {}", uri);

    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      h.onError(e);
    } catch (ExecutionException e) {
      h.onError(e.getCause() != null ? e.getCause() : e);
    }
  }

  @Override
  public void close() {
    WebSocketSession s = sessionRef.getAndSet(null);
    if (s != null && s.isOpen()) {
      try {
        s.close();
      } catch (Exception e) {
        requireInbound().onError(e);
      }
    }
    requireInbound().onState(TransportState.DISCONNECTED);
  }

  @Override
  public void sendText(String text) {
    WebSocketSession s = sessionRef.get();
    if (s == null || !s.isOpen()) {
      throw new IllegalStateException("WebSocket not connected");
    }
    try {
      s.sendMessage(new TextMessage(text));
    } catch (Exception e) {
      requireInbound().onError(e);
    }
  }

  @Override
  protected void handleTextMessage(WebSocketSession session, TextMessage message) {
    requireInbound().onText(message.getPayload());
  }

  @Override
  public void handleTransportError(WebSocketSession session, Throwable exception) {
    requireInbound().onError(exception);
  }

  @Override
  public void afterConnectionEstablished(WebSocketSession session) {
    session.setTextMessageSizeLimit(5 * 1024 * 1024); // e.g. 5MB
    session.setBinaryMessageSizeLimit(5 * 1024 * 1024);
    requireInbound().onState(TransportState.CONNECTED);
  }

  @Override
  public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
    requireInbound().onState(TransportState.DISCONNECTED);
    log.info("WS closed: {} {}", status.getCode(), status.getReason());
  }

  private InboundHandler requireInbound() {
    if (inbound == null)
      throw new IllegalStateException("InboundHandler not set");
    return inbound;
  }
}
