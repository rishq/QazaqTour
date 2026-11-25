package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class as5 extends js5 {
    public as5(j0z j0zVar) {
        super(j0zVar);
        lxy lxyVar = q0z.a;
    }

    public final String c() {
        lxy lxyVar = q0z.a;
        lxy lxyVar2 = this.a;
        if (lxyVar2 instanceof j0z) {
            return ((j0z) lxyVar2).e;
        }
        gww.k(lxyVar2, "tried to get comment text from ");
        return null;
    }
}
