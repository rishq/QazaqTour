package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class edt {
    public static final edt d = new edt(0, false, false);
    public static final edt e = new edt(500, true, false);
    public static final edt f;
    public final short a;
    public final boolean b;
    public final boolean c;

    static {
        new edt(100L, true, false);
        f = new edt(0L, false, true);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public edt(long j, boolean z, boolean z2) {
        this.b = z;
        this.a = (int) j;
        if (z2) {
            oo3.w("shouldRetry must be false when completeWithoutFailure is set to true", !z);
        }
        this.c = z2;
    }
}
