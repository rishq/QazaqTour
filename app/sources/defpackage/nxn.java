package defpackage;

import com.alltrails.infra.deeplink.navtypes.ResultEntryPoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class nxn {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ResultEntryPoint.values().length];
        try {
            iArr[ResultEntryPoint.Camera.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ResultEntryPoint.Logbook.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ResultEntryPoint.Profile.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ResultEntryPoint.Upload.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
