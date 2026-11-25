package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
final class TileStoreGenericEventCallbackNative implements TileStoreGenericEventCallback {
    private long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class TileStoreGenericEventCallbackPeerCleaner implements Runnable {
        private long peer;

        public TileStoreGenericEventCallbackPeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileStoreGenericEventCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private TileStoreGenericEventCallbackNative(long j) {
        this.peer = j;
        CleanerService.register(this, new TileStoreGenericEventCallbackPeerCleaner(j));
    }

    public static native void cleanNativePeer(long j);

    @Override // com.mapbox.common.TileStoreGenericEventCallback
    public native void run(TileStoreGenericEvent tileStoreGenericEvent);
}
