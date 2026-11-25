package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tlk implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ zyu d;
    public final /* synthetic */ gh5 e;

    public /* synthetic */ tlk(o7l o7lVar, zyu zyuVar, gh5 gh5Var, byte b) {
        this.b = b;
        this.c = o7lVar;
        this.d = zyuVar;
        this.e = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        y05 y05Var = y05.a;
        gh5 gh5Var = this.e;
        zyu zyuVar = this.d;
        o7l o7lVar = this.c;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarV = szr.V(ut3.V0(ut3.H0(o7lVar, 0.0f, 8.0f, 1), czg.Max), zyuVar, 14);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarV);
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
                    gh5Var.invoke(y05Var, wceVar, 6);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarV2 = szr.V(ut3.V0(ut3.H0(o7lVar, 0.0f, 8.0f, 1), czg.Max), zyuVar, 14);
                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar2, 0);
                    int iQ0 = al6.q0(wceVar2);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarV2);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA2, ik5.g);
                    h7z.f(wceVar2, q2qVarP2, ik5.f);
                    wa1 wa1Var = ik5.j;
                    if (wceVar2.S || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                        u.z(iQ0, wceVar2, iQ0, wa1Var);
                    }
                    h7z.f(wceVar2, o7lVarF2, ik5.d);
                    gh5Var.invoke(y05Var, wceVar2, 6);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
