package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oa30 extends n7l implements suh {
    public tg9 p;
    public boolean q;
    public Function2 r;

    @Override // defpackage.suh
    public final nok c(final ook ookVar, znk znkVar, long j) {
        tg9 tg9Var = this.p;
        tg9 tg9Var2 = tg9.Vertical;
        int iJ = tg9Var != tg9Var2 ? 0 : b96.j(j);
        tg9 tg9Var3 = this.p;
        tg9 tg9Var4 = tg9.Horizontal;
        final jdq jdqVarS = znkVar.S(e96.a(iJ, (this.p == tg9Var2 || !this.q) ? b96.h(j) : Integer.MAX_VALUE, tg9Var3 == tg9Var4 ? b96.i(j) : 0, (this.p == tg9Var4 || !this.q) ? b96.g(j) : Integer.MAX_VALUE));
        final int iD = ixr.d(jdqVarS.b, b96.j(j), b96.h(j));
        final int iD2 = ixr.d(jdqVarS.c, b96.i(j), b96.g(j));
        return ook.w0(ookVar, iD, iD2, new Function1() { // from class: na30
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Function2 function2 = this.b.r;
                jdq jdqVar = jdqVarS;
                idq.n((idq) obj, jdqVar, ((mug) function2.invoke(new uug((((long) (iD - jdqVar.b)) << 32) | (((long) (iD2 - jdqVar.c)) & 4294967295L)), ookVar.getLayoutDirection())).a);
                return Unit.a;
            }
        });
    }
}
