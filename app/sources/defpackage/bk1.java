package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bk1 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g430 c;
    public final /* synthetic */ aso d;
    public final /* synthetic */ gh5 e;

    public /* synthetic */ bk1(g430 g430Var, aso asoVar, gh5 gh5Var, byte b) {
        this.b = b;
        this.c = g430Var;
        this.d = asoVar;
        this.e = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        gh5 gh5Var = this.e;
        aso asoVar = this.d;
        g430 g430Var = this.c;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    bx9 bx9Var = ka6.a;
                    long j = ((vz4) wceVar.n(wa6.a)).a;
                    isg.b(bx9Var.a(Float.valueOf((!((t05) wceVar.n(u05.a)).g() ? ((double) uq50.R(j)) < 0.5d : ((double) uq50.R(j)) > 0.5d) ? 0.6f : 0.74f)), szr.K(597057613, wceVar, new bk1(g430Var, asoVar, gh5Var, b2)), wceVar, 56);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarG = phw.g(ut3.E0(p45.j0(phw.e(l7l.b, 1.0f), g430Var), asoVar), 56.0f);
                    idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 54);
                    int iQ0 = al6.q0(wceVar2);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarG);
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
