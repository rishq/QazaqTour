package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qq3 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ aso c;
    public final /* synthetic */ gh5 d;

    public /* synthetic */ qq3(aso asoVar, gh5 gh5Var, byte b) {
        this.b = b;
        this.c = asoVar;
        this.d = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        gh5 gh5Var = this.d;
        aso asoVar = this.c;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wmy.a(((q510) wceVar.n(r510.b)).k, szr.K(165539859, wceVar, new qq3(asoVar, gh5Var, b2)), wceVar, 48);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarE0 = ut3.E0(phw.a(l7l.b, bq3.a, bq3.b), asoVar);
                    idu iduVarA = hdu.a(al6.f, jy9.m, wceVar2, 54);
                    int iQ0 = al6.q0(wceVar2);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarE0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    wa1 wa1Var = ik5.j;
                    if (wceVar2.S || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                        u.z(iQ0, wceVar2, iQ0, wa1Var);
                    }
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    gh5Var.invoke(kdu.a, wceVar2, 6);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
