package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p570 extends wgw {
    public final ot60 h;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ p570(ot60 ot60Var) {
        Object obj = null;
        super(false, obj, obj, (byte) 1);
        this.h = ot60Var;
    }

    @Override // defpackage.wgw
    public final String w() {
        try {
            return (String) this.h.call();
        } catch (Exception e) {
            i1f.q(e);
            return null;
        }
    }
}
