package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ek1 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ y3e c;

    public /* synthetic */ ek1(y3e y3eVar, byte b) {
        this.b = b;
        this.c = y3eVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        kdu kduVar = kdu.a;
        float f = 1.0f;
        y3e y3eVar = this.c;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarC = phw.c(l7l.b, 1.0f);
                    idu iduVarA = hdu.a(al6.c, jy9.m, wceVar, 54);
                    int iQ0 = al6.q0(wceVar);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarC);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    wa1 wa1Var = ik5.j;
                    if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                        u.z(iQ0, wceVar, iQ0, wa1Var);
                    }
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    y3eVar.invoke(kduVar, wceVar, 6);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    y3eVar.invoke(kduVar, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                wce wceVar3 = (wce) rk5Var;
                if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar3.F0(-1691869137);
                    long j = ((vz4) wceVar3.n(wa6.a)).a;
                    if (!((t05) wceVar3.n(u05.a)).g() ? uq50.R(j) >= 0.5d : uq50.R(j) <= 0.5d) {
                        f = 0.87f;
                    }
                    wceVar3.w(false);
                    isg.b(ka6.a.a(Float.valueOf(f)), szr.K(-308149173, wceVar3, new ek1(y3eVar, b2)), wceVar3, 56);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
