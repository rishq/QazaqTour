package defpackage;

import android.view.FrameMetrics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uh1 implements m0e {
    public long b;
    public final double c;

    public uh1(long j, double d) {
        this.b = j;
        this.c = d;
    }

    @Override // defpackage.m0e
    public final void a(long j) {
        this.b = j;
    }

    @Override // defpackage.m0e
    public final long b(FrameMetrics frameMetrics) {
        frameMetrics.getClass();
        return d(frameMetrics) - frameMetrics.getMetric(8);
    }

    @Override // defpackage.m0e
    public final long c(FrameMetrics frameMetrics) {
        frameMetrics.getClass();
        if (frameMetrics.getMetric(9) == 1) {
            return 0L;
        }
        long metric = frameMetrics.getMetric(8) - ((long) (this.b * this.c));
        if (metric < 0) {
            return 0L;
        }
        return metric;
    }

    @Override // defpackage.m0e
    public final long d(FrameMetrics frameMetrics) {
        frameMetrics.getClass();
        return frameMetrics.getMetric(11);
    }
}
