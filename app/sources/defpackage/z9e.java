package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z9e extends bl20 {
    public final lce c;
    public final g1s d;

    public z9e(lce lceVar, kpe kpeVar) {
        lceVar.getClass();
        kpeVar.getClass();
        this.c = lceVar;
        cgu cguVar = new cgu(new ia((Object) kpeVar, (Continuation) null, (byte) 26));
        mr4 mr4VarG = a930.G(this);
        t4x t4xVar = new t4x(0L, Long.MAX_VALUE);
        hfe hfeVar = hfe.b;
        this.d = oo3.U(cguVar, mr4VarG, t4xVar, chj.Z(hfe.c));
    }

    public final void B6(gqf gqfVar) {
        if (gqfVar instanceof eqf) {
            this.c.a(new hce(((eqf) gqfVar).f.c), a930.G(this));
        } else {
            if (gqfVar instanceof fqf) {
                return;
            }
            k530.a();
        }
    }
}
