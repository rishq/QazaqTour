package defpackage;

import com.mapbox.maps.GeoJSONSourceData;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class mje {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[GeoJSONSourceData.Type.values().length];
        try {
            iArr[GeoJSONSourceData.Type.FEATURE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GeoJSONSourceData.Type.GEOMETRY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[GeoJSONSourceData.Type.LIST.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[GeoJSONSourceData.Type.STRING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
