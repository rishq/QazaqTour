package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fac extends bl20 {
    public final xac c;
    public final e6x d;
    public final g1s e;
    public y1x f;

    public fac(xac xacVar) {
        xacVar.getClass();
        this.c = xacVar;
        e6x e6xVarO = al6.O(hac.a);
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
        ln1.f0(a930.G(this), null, null, new jn5((Object) this, (Continuation) null, (byte) 20), 3);
    }

    @Override // defpackage.bl20
    public final void A6() {
        B6();
        e6x e6xVar = this.d;
        e6xVar.getClass();
        e6xVar.m(null, hac.a);
        this.c.a.l(null);
    }

    public final void B6() {
        y1x y1xVar = this.f;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.f = null;
        e6x e6xVar = this.d;
        Object value = e6xVar.getValue();
        iac iacVar = value instanceof iac ? (iac) value : null;
        if (iacVar == null) {
            return;
        }
        iac iacVarA = iac.a(iacVar, 0, false, 11);
        e6xVar.getClass();
        e6xVar.m(null, iacVarA);
    }
}
