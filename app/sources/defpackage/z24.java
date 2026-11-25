package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z24 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;

    public /* synthetic */ z24(float f, byte b) {
        this.b = b;
        this.c = f;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        float f = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 17) != 16)) {
                    rj3.a(phw.n(uq50.m(l7lVar, 2.0f, vz4.e, pwt.a), f), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                ookVar.getClass();
                znkVar.getClass();
                jdq jdqVarS = znkVar.S(((b96) obj3).a);
                float fX0 = ookVar.x0(0.33666667f * f);
                int i2 = jdqVarS.b;
                return ook.w0(ookVar, i2, jdqVarS.c, new ir(jdqVarS, (int) (fX0 - (i2 / 2)), (byte) 4));
            case 2:
                ook ookVar2 = (ook) obj;
                znk znkVar2 = (znk) obj2;
                ookVar2.getClass();
                znkVar2.getClass();
                jdq jdqVarS2 = znkVar2.S(((b96) obj3).a);
                float fX1 = ookVar2.x0(0.66333336f * f);
                int i3 = jdqVarS2.b;
                return ook.w0(ookVar2, i3, jdqVarS2.c, new ir(jdqVarS2, (int) (fX1 - (i3 / 2)), (byte) 3));
            case 3:
                ook ookVar3 = (ook) obj;
                znk znkVar3 = (znk) obj2;
                ookVar3.getClass();
                znkVar3.getClass();
                jdq jdqVarS3 = znkVar3.S(((b96) obj3).a);
                return ook.w0(ookVar3, jdqVarS3.b, jdqVarS3.c, new uyc(f, jdqVarS3, (byte) 1));
            case 4:
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar.getClass();
                wce wceVar2 = (wce) ((rk5) obj2);
                wceVar2.F0(-1153020165);
                o7l o7lVarH0 = ut3.H0(o7lVar, f, 0.0f, 2);
                wceVar2.w(false);
                return o7lVarH0;
            case 5:
                ik3 ik3Var = (ik3) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ik3Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                }
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    float fC = ik3Var.c();
                    x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar3, 0);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, x05VarA, ik5.g);
                    h7z.f(wceVar3, q2qVarP, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF, ik5.d);
                    wceVar3.F0(1580301742);
                    Iterator it = str.a.iterator();
                    while (it.hasNext()) {
                        str.d(fC, f, (List) it.next(), wceVar3, 0);
                    }
                    wceVar3.w(false);
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 6:
                ook ookVar4 = (ook) obj;
                znk znkVar4 = (znk) obj2;
                ookVar4.getClass();
                znkVar4.getClass();
                jdq jdqVarS4 = znkVar4.S(((b96) obj3).a);
                return ook.w0(ookVar4, jdqVarS4.b, (int) (jdqVarS4.c * f), new c53(jdqVarS4, (byte) 25));
            default:
                ook ookVar5 = (ook) obj;
                znk znkVar5 = (znk) obj2;
                b96 b96Var = (b96) obj3;
                ookVar5.getClass();
                znkVar5.getClass();
                jdq jdqVarS5 = znkVar5.S(b96.a(b96Var.a, 0, 0, 0, Integer.MAX_VALUE, 3));
                long j = b96Var.a;
                int iG = b96.g(j) - ookVar5.N(f);
                int i4 = iG >= 0 ? iG : 0;
                float f2 = (!b96.c(j) || (i = jdqVarS5.c) <= i4) ? 1.0f : i4 / i;
                return ook.w0(ookVar5, gmk.b(jdqVarS5.b * f2), gmk.b(jdqVarS5.c * f2), new uyc(jdqVarS5, f2, (byte) 4));
        }
    }
}
