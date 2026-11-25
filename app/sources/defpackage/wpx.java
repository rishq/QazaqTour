package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wpx implements ww, yw {
    public static final wpx a = new wpx();

    @Override // defpackage.yw
    public final boolean a(st2 st2Var) {
        int i = vpx.b[st2Var.e.ordinal()];
        return i == 1 || i == 2 || i == 3 || i == 4 || i == 5;
    }

    public final String toString() {
        return "SumAggregation";
    }
}
