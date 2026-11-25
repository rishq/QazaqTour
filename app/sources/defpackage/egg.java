package defpackage;

import io.opentelemetry.api.trace.StatusCode;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class egg {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[StatusCode.values().length];
        a = iArr;
        try {
            iArr[StatusCode.UNSET.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[StatusCode.OK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[StatusCode.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
