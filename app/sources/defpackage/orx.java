package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class orx implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ srx c;
    public final /* synthetic */ o7l d;

    public /* synthetic */ orx(srx srxVar, o7l o7lVar) {
        this.c = srxVar;
        this.d = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long jD;
        byte b = this.b;
        o7l o7lVar = this.d;
        srx srxVar = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                s2j.B(srxVar, o7lVar, (rk5) obj, p45.i0(1));
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    float f = srxVar.a;
                    if (f == 0.0f) {
                        wceVar.F0(-1312497576);
                        mx8 mx8Var = zfx.a;
                        jD = zy8.d.d(wceVar);
                        wceVar.w(false);
                    } else if (f == 1.0f) {
                        wceVar.F0(-1312495432);
                        mx8 mx8Var2 = zfx.a;
                        jD = az8.d.d(wceVar);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1312493128);
                        mx8 mx8Var3 = zfx.a;
                        jD = ry8.d.d(wceVar);
                        wceVar.w(false);
                    }
                    o7l o7lVarN = yg8.n(o7lVar, ((vz4) qgw.a(jD, null, "animatedContainerColor", wceVar, 384, 10).getValue()).a, pwt.b(24.0f));
                    g42 g42Var = al6.d;
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarN);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF, wa1Var4);
                    l7l l7lVar = l7l.b;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    float f2 = y29.G;
                    o7l o7lVarF0 = ut3.F0(o7lVarE, f2);
                    x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
                    long j = jD;
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarF0);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA2, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    if (srxVar.g) {
                        wceVar.F0(-1826112634);
                        float f3 = srxVar.a;
                        t2j.A(f3, f3 == 0.0f || f3 == 1.0f, j, phw.e(l7lVar, 1.0f), wceVar, 3072);
                        wceVar = wceVar;
                        jwo.t(l7lVar, y29.C, wceVar, false);
                    } else {
                        wceVar.F0(-1825761869);
                        wceVar.w(false);
                    }
                    t2j.D(srxVar.b, srxVar.c, phw.e(l7lVar, 1.0f), wceVar, 384);
                    e78.d(wceVar, phw.g(l7lVar, y29.A));
                    wce wceVar2 = wceVar;
                    vlf.u.I(srxVar.d, null, null, o29.d, null, 0, 0, null, null, null, wceVar2, 0, 0, 1014);
                    wceVar2.w(true);
                    jy9.t.C(phw.e(l7lVar, 1.0f), null, 0.0f, wceVar2, 6, 6);
                    t2j.i(srxVar.e, srxVar.f, ut3.F0(phw.e(l7lVar, 1.0f), f2), wceVar2, 0);
                    wceVar2.w(true);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ orx(srx srxVar, o7l o7lVar, int i) {
        this.c = srxVar;
        this.d = o7lVar;
    }
}
