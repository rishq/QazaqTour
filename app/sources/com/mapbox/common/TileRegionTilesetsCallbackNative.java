package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
final class TileRegionTilesetsCallbackNative implements TileRegionTilesetsCallback {
    private long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class TileRegionTilesetsCallbackPeerCleaner implements Runnable {
        private long peer;

        public TileRegionTilesetsCallbackPeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileRegionTilesetsCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private TileRegionTilesetsCallbackNative(long j) {
        this.peer = j;
        CleanerService.register(this, new TileRegionTilesetsCallbackPeerCleaner(j));
    }

    public static native void cleanNativePeer(long j);

    @Override // com.mapbox.common.TileRegionTilesetsCallback
    public native void run(Expected<TileRegionError, TilesetDescriptor> expected);
}
