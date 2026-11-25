package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n81 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ bwq i;
    public final /* synthetic */ uhl j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n81(bwq bwqVar, uhl uhlVar, byte b) {
        super(2);
        this.h = b;
        this.i = bwqVar;
        this.j = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        uhl uhlVar = this.j;
        bwq bwqVar = this.i;
        byte b2 = 0;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Number) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = qa0.r;
                        wceVar.R0(objO0);
                    }
                    o7l o7lVarC = yhv.c(l7l.b, false, (Function1) objO0);
                    boolean zJ = wceVar.j(bwqVar);
                    Object objO1 = wceVar.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new k81(bwqVar, (byte) 1);
                        wceVar.R0(objO1);
                    }
                    o7l o7lVarK = a930.k(cn3.n0(o7lVarC, (Function1) objO1), bwqVar.getCanCalculatePosition() ? 1.0f : 0.0f);
                    bx9 bx9Var = o81.a;
                    Function2 function2 = (Function2) uhlVar.getValue();
                    Object objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = xx.e;
                        wceVar.R0(objO2);
                    }
                    mok mokVar = (mok) objO2;
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarK);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVar, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    function2.invoke(wceVar, 0);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    isg.b(o81.b.a(Boolean.TRUE), szr.K(1022273628, wceVar2, new n81(bwqVar, uhlVar, b2)), wceVar2, 56);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
