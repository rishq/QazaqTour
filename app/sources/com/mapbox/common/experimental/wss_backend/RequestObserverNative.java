package com.mapbox.common.experimental.wss_backend;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.HttpRequestError;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
final class RequestObserverNative implements RequestObserver {
    protected long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class RequestObserverPeerCleaner implements Runnable {
        private long peer;

        public RequestObserverPeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            RequestObserverNative.cleanNativePeer(this.peer);
        }
    }

    public RequestObserverNative(long j) {
        this.peer = j;
        CleanerService.register(this, new RequestObserverPeerCleaner(j));
    }

    public static native void cleanNativePeer(long j);

    @Override // com.mapbox.common.experimental.wss_backend.RequestObserver
    public native void onData(long j, WsOpCode wsOpCode, boolean z);

    @Override // com.mapbox.common.experimental.wss_backend.RequestObserver
    public native void onFailed(long j, HttpRequestError httpRequestError, Integer num);

    @Override // com.mapbox.common.experimental.wss_backend.RequestObserver
    public native void onResponse(long j, ResponseData responseData);

    @Override // com.mapbox.common.experimental.wss_backend.RequestObserver
    public native void onSucceeded(long j);

    @Override // com.mapbox.common.experimental.wss_backend.RequestObserver
    public native void onSwitchingProtocols(long j);
}
