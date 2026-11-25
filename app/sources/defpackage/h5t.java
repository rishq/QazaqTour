package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h5t extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final z3t d;
    public final vi e;
    public final sm3 f;
    public final eh4 g;

    public h5t(z3t z3tVar, vi viVar) {
        aaa aaaVar;
        z3tVar.getClass();
        if ((31 & 4) != 0) {
            aaa aaaVar2 = aaa.b;
            aaaVar2.getClass();
            aaaVar = aaaVar2;
        } else {
            aaaVar = null;
        }
        this.c = new b6x(new i5t(-1L, null, aaaVar, (31 & 8) != 0 ? new bgg(jaa.b) : null, false));
        this.d = z3tVar;
        this.e = viVar;
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.f = sm3VarI;
        this.g = j740.S(sm3VarI);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (i5t) this.c.U4();
    }
}
