package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rk6 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hqw c;

    public /* synthetic */ rk6(hqw hqwVar, byte b) {
        this.b = b;
        this.c = hqwVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        hqw hqwVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarO = o41.O(l7lVar);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarO);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    v5g.p("Contextual nav", "Push a page, then dismiss from either.", wceVar, 54);
                    jy9 jy9Var = jy9.r;
                    apy apyVar = new apy("Open detail");
                    apy apyVar2 = new apy("Open detail");
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new qk6(hqwVar, (byte) 1);
                        wceVar.R0(objO0);
                    }
                    jy9Var.t(apyVar, apyVar2, (Function0) objO0, ut3.F0(l7lVar, y29.G), null, false, false, null, null, 0, 0, wceVar, 384, 0, 4080);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    boolean zH = wceVar2.h(hqwVar);
                    Object objO1 = wceVar2.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new g32(hqwVar, (byte) 20);
                        wceVar2.R0(objO1);
                    }
                    svk.b(cn3.n0(l7lVar, (Function1) objO1), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
