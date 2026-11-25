package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c51 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c51(long j, o7l o7lVar) {
        this.c = j;
        this.d = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.d;
        long j = this.c;
        switch (b) {
            case 0:
                o7l o7lVar = (o7l) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.w0();
                } else if (j != 9205357640488583168L) {
                    wceVar.F0(-1244013944);
                    o7l o7lVarM = phw.m(o7lVar, ip9.b(j), ip9.a(j), 0.0f, 0.0f, 12);
                    mok mokVarC = rj3.c(jy9.d, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarM);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    g51.b(0, 1, wceVar, null);
                    wceVar.w(true);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1243644858);
                    g51.b(0, 0, wceVar, o7lVar);
                    wceVar.w(false);
                }
                return Unit.a;
            default:
                r7w r7wVar = (r7w) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                chg chgVar = chg.v;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarR = phw.r(phw.g(l7l.b, cn1.b0(wceVar2, (int) (4294967295L & j))), cn1.b0(wceVar2, (int) (j >> 32)));
                    int i = c3j.a[r7wVar.ordinal()];
                    if (i == 1) {
                        wceVar2.F0(-1350291631);
                        chgVar.p(o7lVarR, wceVar2, 0);
                        wceVar2.w(false);
                    } else if (i == 2) {
                        wceVar2.F0(-1350286414);
                        chgVar.f(o7lVarR, wceVar2, 0);
                        wceVar2.w(false);
                    } else {
                        if (i != 3) {
                            throw yjx.p(wceVar2, -1350294358, false);
                        }
                        wceVar2.F0(-1350281232);
                        chgVar.s(o7lVarR, wceVar2, 0);
                        wceVar2.w(false);
                    }
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ c51(long j, r7w r7wVar) {
        this.c = j;
        this.d = r7wVar;
    }
}
