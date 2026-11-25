package com.mapbox.common;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface EventsServiceInterface {
    void flush(FlushOperationResultCallback flushOperationResultCallback);

    void registerObserver(EventsServiceObserver eventsServiceObserver);

    void sendCrashEvent(CrashEvent crashEvent, EventsServiceResponseCallback eventsServiceResponseCallback);

    void sendEvent(Event event, EventsServiceResponseCallback eventsServiceResponseCallback);

    void sendTurnstileEvent(TurnstileEvent turnstileEvent, EventsServiceResponseCallback eventsServiceResponseCallback);

    void unregisterObserver(EventsServiceObserver eventsServiceObserver);
}
