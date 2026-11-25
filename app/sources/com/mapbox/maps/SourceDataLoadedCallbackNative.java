package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
final class SourceDataLoadedCallbackNative implements SourceDataLoadedCallback {
    private long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    public static class SourceDataLoadedCallbackPeerCleaner implements Runnable {
        private long peer;

        public SourceDataLoadedCallbackPeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            SourceDataLoadedCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private SourceDataLoadedCallbackNative(long j) {
        this.peer = j;
        CleanerService.register(this, new SourceDataLoadedCallbackPeerCleaner(j));
    }

    public static native void cleanNativePeer(long j);

    @Override // com.mapbox.maps.SourceDataLoadedCallback
    public native void run(SourceDataLoaded sourceDataLoaded);
}
