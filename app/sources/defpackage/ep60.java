package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ep60 {
    public static final ep60 b;
    public static final ep60 c;
    public final Throwable a;

    static {
        if (xr60.g) {
            c = null;
            b = null;
        } else {
            c = new ep60(false, null);
            b = new ep60(true, null);
        }
    }

    public ep60(boolean z, RuntimeException runtimeException) {
        this.a = runtimeException;
    }
}
