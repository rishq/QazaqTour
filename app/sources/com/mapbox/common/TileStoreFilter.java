package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class TileStoreFilter {
    protected long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class TileStoreFilterPeerCleaner implements Runnable {
        private long peer;

        public TileStoreFilterPeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileStoreFilter.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileStoreFilter(long j) {
        setPeer(j);
    }

    public static native void cleanNativePeer(long j);

    public static native TileStoreFilter make();

    private void setPeer(long j) {
        this.peer = j;
        if (j == 0) {
            return;
        }
        CleanerService.register(this, new TileStoreFilterPeerCleaner(j));
    }

    public native TileStoreFilter byDomain(TileDataDomain tileDataDomain);

    public native TileStoreFilter byStylePack(String str);

    public native TileStoreFilter byTileDataset(String str);

    public native TileStoreFilter byTileRegion(String str);

    public native TileStoreFilter byTileVersion(String str);

    public native TileStoreFilter excludeResources();

    public native TileStoreFilter excludeTiles();

    public native TileStoreFilter excludeUnavailable();
}
