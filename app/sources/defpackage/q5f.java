package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q5f {
    public final a2k a;

    public q5f(a2k a2kVar) {
        a2kVar.getClass();
        this.a = a2kVar;
    }

    public final void a(p5f p5fVar) {
        p5fVar.getClass();
        r2k r2kVar = p5fVar.a;
        if (r2kVar == null) {
            return;
        }
        boolean z = r2kVar instanceof z33;
        a2k a2kVar = this.a;
        if (z) {
            ((g4k) a2kVar).J6(((z33) r2kVar).c);
            return;
        }
        if (r2kVar instanceof w23) {
            ((g4k) a2kVar).K6((w23) r2kVar);
        } else if (r2kVar instanceof a7c) {
            a2kVar.getClass();
        } else if (r2kVar instanceof h7c) {
            ((g4k) a2kVar).M6(new bba(r2kVar));
        }
    }
}
