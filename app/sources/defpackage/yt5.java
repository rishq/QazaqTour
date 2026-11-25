package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yt5 extends vbh {
    public static yt5 g;

    public static synchronized yt5 k0() {
        yt5 yt5Var;
        yt5Var = g;
        if (yt5Var == null) {
            yt5Var = new yt5();
            g = yt5Var;
        }
        return yt5Var;
    }

    @Override // defpackage.vbh
    public final String C() {
        return "com.google.firebase.perf.SessionsCpuCaptureFrequencyForegroundMs";
    }

    @Override // defpackage.vbh
    public final String J() {
        return "sessions_cpu_capture_frequency_fg_ms";
    }
}
