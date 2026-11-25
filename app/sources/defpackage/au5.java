package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class au5 extends vbh {
    public static au5 g;

    public static synchronized au5 k0() {
        au5 au5Var;
        au5Var = g;
        if (au5Var == null) {
            au5Var = new au5();
            g = au5Var;
        }
        return au5Var;
    }

    @Override // defpackage.vbh
    public final String C() {
        return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyBackgroundMs";
    }

    @Override // defpackage.vbh
    public final String J() {
        return "sessions_memory_capture_frequency_bg_ms";
    }
}
