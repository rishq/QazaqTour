package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.geojson.Point;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class TileStoreImportOptions {
    protected long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class TileStoreImportOptionsPeerCleaner implements Runnable {
        private long peer;

        public TileStoreImportOptionsPeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileStoreImportOptions.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileStoreImportOptions(long j) {
        setPeer(j);
    }

    public static native void cleanNativePeer(long j);

    public static native TileStoreImportOptions make();

    private void setPeer(long j) {
        this.peer = j;
        if (j == 0) {
            return;
        }
        CleanerService.register(this, new TileStoreImportOptionsPeerCleaner(j));
    }

    public native List<Long> getArchiveFileDescriptors();

    public native TileStoreFilter getFilter();

    public native long getMaxImportChunkSize();

    public native Point getStartLocation();

    public native TileStoreImportOptions setArchiveFileDescriptors(List<Long> list);

    public native TileStoreImportOptions setFilter(TileStoreFilter tileStoreFilter);

    public native TileStoreImportOptions setMaxImportChunkSize(long j);

    public native TileStoreImportOptions startLocation(Point point);
}
