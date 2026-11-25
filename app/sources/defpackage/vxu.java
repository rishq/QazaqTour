package defpackage;

import com.google.firebase.perf.metrics.Trace;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class vxu {
    public static final b71 a = b71.d();

    public static void a(Trace trace, k0e k0eVar) {
        int i = k0eVar.a;
        int i2 = k0eVar.c;
        int i3 = k0eVar.b;
        if (i > 0) {
            trace.putMetric(a76.FRAMES_TOTAL.toString(), i);
        }
        if (i3 > 0) {
            trace.putMetric(a76.FRAMES_SLOW.toString(), i3);
        }
        if (i2 > 0) {
            trace.putMetric(a76.FRAMES_FROZEN.toString(), i2);
        }
        StringBuilder sb = new StringBuilder("Screen trace: ");
        fbu.s(i, trace.e, " _fr_tot:", " _fr_slo:", sb);
        sb.append(i3);
        sb.append(" _fr_fzn:");
        sb.append(i2);
        a.a(sb.toString());
    }
}
