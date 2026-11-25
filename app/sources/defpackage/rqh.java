package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class rqh implements ww, yw {
    public static final rqh a = new rqh();

    @Override // defpackage.yw
    public final boolean a(st2 st2Var) {
        ltg ltgVar = st2Var.e;
        return ltgVar == ltg.OBSERVABLE_GAUGE || ltgVar == ltg.GAUGE;
    }

    public final String toString() {
        return "LastValueAggregation";
    }
}
