package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ol3 extends n7l implements gl3, euh {
    public rb6 p;
    public boolean q;

    public static final zis c1(ol3 ol3Var, w4n w4nVar, ge geVar) {
        zis zisVar;
        if (ol3Var.o && ol3Var.q) {
            w4n w4nVarX0 = ln1.x0(ol3Var);
            if (!w4nVar.i1().o) {
                w4nVar = null;
            }
            if (w4nVar != null && (zisVar = (zis) geVar.invoke()) != null) {
                return kf60.s(w4nVarX0, w4nVar, zisVar);
            }
        }
        return null;
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.gl3
    public final Object S(w4n w4nVar, ge geVar, yk6 yk6Var) {
        Object objA0 = al6.a0(new mc2(this, w4nVar, geVar, new ga(this, w4nVar, geVar, (byte) 11), null, (byte) 1), yk6Var);
        return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
    }

    @Override // defpackage.euh
    public final void a0(guh guhVar) {
        this.q = true;
    }
}
