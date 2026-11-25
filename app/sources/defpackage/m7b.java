package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class m7b implements ww, yw {
    public static final m7b b = new m7b(o7b.a);
    public final List a;

    public m7b(List list) {
        this.a = list;
        o7b.a(list);
    }

    @Override // defpackage.yw
    public final boolean a(st2 st2Var) {
        int i = l7b.a[st2Var.e.ordinal()];
        return i == 1 || i == 2;
    }

    public final String toString() {
        return u.l(",recordMinMax=true}", new StringBuilder("ExplicitBucketHistogramAggregation{bucketBoundaries="), this.a);
    }
}
