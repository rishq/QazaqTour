package defpackage;

import com.qazaqtour.infra.network.service.download.area.EndpointPostAreaDownloadBoundary;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class dme {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[EndpointPostAreaDownloadBoundary.b.a.values().length];
        try {
            iArr[EndpointPostAreaDownloadBoundary.b.a.Polygon.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EndpointPostAreaDownloadBoundary.b.a.MultiPolygon.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
