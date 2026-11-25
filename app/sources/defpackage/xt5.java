package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xt5 extends vbh {
    public static xt5 g;

    public static synchronized xt5 k0() {
        xt5 xt5Var;
        xt5Var = g;
        if (xt5Var == null) {
            xt5Var = new xt5();
            g = xt5Var;
        }
        return xt5Var;
    }

    @Override // defpackage.vbh
    public final String C() {
        return "com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs";
    }

    @Override // defpackage.vbh
    public final String J() {
        return "sessions_cpu_capture_frequency_bg_ms";
    }
}
