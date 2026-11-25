package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yss extends bl20 {
    public final cuv c;
    public final g1s d;

    public yss(cuv cuvVar, ote oteVar) {
        cuvVar.getClass();
        oteVar.getClass();
        this.c = cuvVar;
        this.d = oo3.U(new nfd(new gv6(Boolean.FALSE, (byte) 2), new ite(j740.v(new ite(oteVar.e.a(), oteVar, (byte) 0)), oteVar, (byte) 1), new v61(3, (Continuation) null, (byte) 16)), a930.G(this), new t4x(0L, Long.MAX_VALUE), new zss(null, false));
    }

    public final void B6(tss tssVar) {
        boolean z = tssVar instanceof rss;
        cuv cuvVar = this.c;
        if (z) {
            new uvs(((rss) tssVar).a);
            cuvVar.getClass();
        } else {
            if (!(tssVar instanceof sss)) {
                k530.a();
                return;
            }
            if (((sss) tssVar).a) {
                new uvs(hts.INSTANCE);
                cuvVar.getClass();
            } else {
                vvs vvsVar = vvs.INSTANCE;
                cuvVar.getClass();
                vvsVar.getClass();
            }
        }
    }
}
