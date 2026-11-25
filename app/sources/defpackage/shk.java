package defpackage;

import com.mapbox.maps.MapLoadingErrorType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class shk {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[MapLoadingErrorType.values().length];
        try {
            iArr[MapLoadingErrorType.SOURCE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MapLoadingErrorType.TILE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
