package defpackage;

import com.mapbox.common.TileRegionErrorType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class qb20 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[TileRegionErrorType.values().length];
        try {
            iArr[TileRegionErrorType.CANCELED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TileRegionErrorType.TILE_COUNT_EXCEEDED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TileRegionErrorType.DISK_FULL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[TileRegionErrorType.DOES_NOT_EXIST.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[TileRegionErrorType.TILESET_DESCRIPTOR.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[TileRegionErrorType.OTHER.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        a = iArr;
    }
}
