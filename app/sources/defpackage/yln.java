package defpackage;

import com.alltrails.infra.deeplink.navtypes.CameraEntryPoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class yln {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[CameraEntryPoint.values().length];
        try {
            iArr[CameraEntryPoint.Deeplink.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        a = iArr;
    }
}
