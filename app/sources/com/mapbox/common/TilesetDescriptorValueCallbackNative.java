package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
final class TilesetDescriptorValueCallbackNative implements TilesetDescriptorValueCallback {
    private long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class TilesetDescriptorValueCallbackPeerCleaner implements Runnable {
        private long peer;

        public TilesetDescriptorValueCallbackPeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            TilesetDescriptorValueCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private TilesetDescriptorValueCallbackNative(long j) {
        this.peer = j;
        CleanerService.register(this, new TilesetDescriptorValueCallbackPeerCleaner(j));
    }

    public static native void cleanNativePeer(long j);

    @Override // com.mapbox.common.TilesetDescriptorValueCallback
    public native void run(Expected<String, Value> expected);
}
