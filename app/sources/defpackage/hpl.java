package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hpl implements hhm, uo6 {
    public final mxt b;
    public final hz0 c;
    public final itj d;
    public final e6x e;
    public final g1s f;
    public mr4 g;
    public boolean h;
    public boolean i;

    public hpl(mxt mxtVar, hz0 hz0Var, itj itjVar) {
        hz0Var.getClass();
        itjVar.getClass();
        this.b = mxtVar;
        this.c = hz0Var;
        this.d = itjVar;
        e6x e6xVarO = al6.O(epl.a);
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        fhmVar.getClass();
        if (fhmVar instanceof qkm) {
            ukm ukmVar = ((qkm) fhmVar).b;
            Continuation continuation = null;
            tkm tkmVar = ukmVar instanceof tkm ? (tkm) ukmVar : null;
            if (tkmVar == null || tkmVar.a == null || this.i || this.h) {
                return;
            }
            this.h = true;
            mr4 mr4Var = this.g;
            if (mr4Var != null) {
                ln1.f0(mr4Var, null, null, new wdj((Object) this, continuation, (byte) 11), 3);
            }
        }
    }

    public final void a(om0 om0Var) {
        b40 b40Var = (b40) ((jtj) this.d).a.K();
        this.c.b(new hfm(om0Var, b40Var != null ? Long.valueOf(b40Var.getTrailId()) : null));
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        this.g = mr4Var;
    }
}
