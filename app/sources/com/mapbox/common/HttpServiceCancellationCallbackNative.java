package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
final class HttpServiceCancellationCallbackNative implements HttpServiceCancellationCallback {
    private long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class HttpServiceCancellationCallbackPeerCleaner implements Runnable {
        private long peer;

        public HttpServiceCancellationCallbackPeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpServiceCancellationCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private HttpServiceCancellationCallbackNative(long j) {
        this.peer = j;
        CleanerService.register(this, new HttpServiceCancellationCallbackPeerCleaner(j));
    }

    public static native void cleanNativePeer(long j);

    @Override // com.mapbox.common.HttpServiceCancellationCallback
    public native void run(long j, HttpRequest httpRequest);
}
