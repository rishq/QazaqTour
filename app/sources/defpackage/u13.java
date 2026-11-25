package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class u13 implements ww, yw {
    public static final u13 a = new u13();

    @Override // defpackage.yw
    public final boolean a(st2 st2Var) {
        int i = t13.a[st2Var.e.ordinal()];
        return i == 1 || i == 2;
    }

    public final String toString() {
        return "Base2ExponentialHistogramAggregation{maxBuckets=160,maxScale=20,recordMinMax=true}";
    }
}
