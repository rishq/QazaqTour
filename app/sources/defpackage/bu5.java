package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bu5 extends vbh {
    public static bu5 g;

    public static synchronized bu5 k0() {
        bu5 bu5Var;
        bu5Var = g;
        if (bu5Var == null) {
            bu5Var = new bu5();
            g = bu5Var;
        }
        return bu5Var;
    }

    @Override // defpackage.vbh
    public final String C() {
        return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyForegroundMs";
    }

    @Override // defpackage.vbh
    public final String J() {
        return "sessions_memory_capture_frequency_fg_ms";
    }
}
