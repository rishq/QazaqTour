package defpackage;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pfz implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ qfz c;

    public /* synthetic */ pfz(qfz qfzVar) {
        this.c = qfzVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        qfz qfzVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarE = phw.e(l7lVar, 0.8f);
                    zfx.b.getClass();
                    o7l o7lVarN = yg8.n(hzg.i(o7lVarE, pwt.b(y29.p)), py8.d.d(wceVar), bb20.k);
                    float f = y29.E;
                    o7l o7lVarF0 = ut3.F0(o7lVarN, f);
                    x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.p, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarF0);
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
                    r9j.a(qfzVar.b, wceVar, 0);
                    vlf.u.y(qfzVar.a, phw.e(l7lVar, 1.0f), new uhy(3), l29.d, riy.Size200, null, null, 0, 0, null, wceVar, 24624, 0, 992);
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.l, wceVar, 0);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    wceVar.F0(-644590409);
                    Iterator it = qfzVar.c.b.iterator();
                    while (it.hasNext()) {
                        r9j.z((ryk) it.next(), new uvh(1.0f, true), wceVar, 0);
                    }
                    jwo.r(wceVar, false, true, true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                r9j.y(qfzVar, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ pfz(qfz qfzVar, int i) {
        this.c = qfzVar;
    }
}
