package defpackage;

import android.view.FrameMetrics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zh1 implements m0e, thy {
    public final double b;

    public zh1(double d) {
        this.b = Math.cos((d * 3.141592653589793d) / 180.0d);
    }

    @Override // defpackage.thy
    public String G() {
        return thy.H("text_" + this.b);
    }

    @Override // defpackage.m0e
    public long b(FrameMetrics frameMetrics) {
        frameMetrics.getClass();
        return d(frameMetrics) - frameMetrics.getMetric(8);
    }

    @Override // defpackage.m0e
    public long c(FrameMetrics frameMetrics) {
        frameMetrics.getClass();
        if (frameMetrics.getMetric(9) == 1) {
            return 0L;
        }
        long metric = frameMetrics.getMetric(8) - ((long) (frameMetrics.getMetric(13) * this.b));
        if (metric < 0) {
            return 0L;
        }
        return metric;
    }

    @Override // defpackage.m0e
    public long d(FrameMetrics frameMetrics) {
        frameMetrics.getClass();
        return frameMetrics.getMetric(11);
    }

    public gd20 e(double d, double d2) {
        return new gd20(d2 * this.b, d);
    }

    @Override // defpackage.thy
    public String getName() {
        return "RatingText";
    }

    @Override // defpackage.m0e
    public void a(long j) {
    }
}
