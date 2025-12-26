
package com.davidherod.markets.data.application;

import com.davidherod.markets.data.domain.model.Subscription;
import com.davidherod.markets.data.domain.port.in.MarketDataEvent;
import com.davidherod.markets.data.domain.port.in.MarketDataFeed;
import com.davidherod.markets.data.domain.port.in.MarketDataListener;
import com.davidherod.markets.data.domain.port.out.DataFeedTransport;
import com.davidherod.markets.data.domain.port.out.TransportState;

import java.time.Instant;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public class MarketDataFeedService implements MarketDataFeed {

  private final DataFeedTransport transport;
  private final FeedProtocol protocol;
  private final Set<MarketDataListener> listeners = new CopyOnWriteArraySet<>();

  public MarketDataFeedService(DataFeedTransport transport, FeedProtocol protocol) {
    this.transport = transport;
    this.protocol = protocol;

    this.transport.setInboundHandler(new DataFeedTransport.InboundHandler() {
      @Override
      public void onText(String payload) {
        emit(new MarketDataEvent.Raw(payload, Instant.now()));
      }

      @Override
      public void onState(TransportState state) {
        emit(new MarketDataEvent.State(
            switch (state) {
              case CONNECTING -> MarketDataEvent.State.Type.CONNECTING;
              case CONNECTED -> MarketDataEvent.State.Type.CONNECTED;
              case DISCONNECTED -> MarketDataEvent.State.Type.DISCONNECTED;
            },
            Instant.now()));
      }

      @Override
      public void onError(Throwable error) {
        emit(new MarketDataEvent.Error(error, Instant.now()));
      }
    });
  }

  @Override
  public void connect() {
    transport.open();
  }

  @Override
  public void disconnect() {
    transport.close();
  }

  @Override
  public void subscribe(Subscription subscription) {
    // transport.sendText(protocol.subscribe(subscription));
  }

  @Override
  public void unsubscribe(Subscription subscription) {
    transport.sendText(protocol.unsubscribe(subscription));
  }

  @Override
  public void registerListener(MarketDataListener listener) {
    listeners.add(listener);
  }

  @Override
  public void unregisterListener(MarketDataListener listener) {
    listeners.remove(listener);
  }

  private void emit(MarketDataEvent event) {
    for (MarketDataListener l : listeners) {
      try {
        l.onEvent(event);
      } catch (Exception ignored) {
        // avoid one bad listener killing the feed
      }
    }
  }

  /** Keeps message formats out of the service. */
  public interface FeedProtocol {
    String subscribe(Subscription s);

    String unsubscribe(Subscription s);
  }
}
