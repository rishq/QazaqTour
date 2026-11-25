package defpackage;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cgj implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ m1r c;

    public /* synthetic */ cgj(m1r m1rVar, byte b) {
        this.b = b;
        this.c = m1rVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        m1r m1rVar = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                egj.k(m1rVar, rk5Var, p45.i0(1));
                break;
            case 1:
                num.getClass();
                shj.b(m1rVar, rk5Var, p45.i0(1));
                break;
            case 2:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    j42 j42Var = new j42(12.0f, true, new b31((byte) 25));
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarF0 = ut3.F0(yg8.n(o7lVarE, py8.d.d(wceVar), bb20.k), 12.0f);
                    x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 6);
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
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    shj.b(m1rVar, wceVar, 0);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            case 3:
                int iIntValue2 = num.intValue();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    m1rVar.a(l7lVar, wceVar2, 6);
                } else {
                    wceVar2.w0();
                }
                break;
            case 4:
                int iIntValue3 = num.intValue();
                wce wceVar3 = (wce) rk5Var;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    m1rVar.b(l7lVar, wceVar3, 6);
                } else {
                    wceVar3.w0();
                }
                break;
            case 5:
                int iIntValue4 = num.intValue();
                wce wceVar4 = (wce) rk5Var;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    Iterator<E> it = k1r.getEntries().iterator();
                    while (it.hasNext()) {
                        m1rVar.e((k1r) it.next(), wceVar4, 0);
                    }
                } else {
                    wceVar4.w0();
                }
                break;
            case 6:
                int iIntValue5 = num.intValue();
                wce wceVar5 = (wce) rk5Var;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    Iterator<E> it2 = j1r.getEntries().iterator();
                    while (it2.hasNext()) {
                        m1rVar.c((j1r) it2.next(), wceVar5, 0);
                    }
                } else {
                    wceVar5.w0();
                }
                break;
            case 7:
                int iIntValue6 = num.intValue();
                wce wceVar6 = (wce) rk5Var;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    Iterator<E> it3 = l1r.getEntries().iterator();
                    while (it3.hasNext()) {
                        m1rVar.d((l1r) it3.next(), wceVar6, 48);
                    }
                } else {
                    wceVar6.w0();
                }
                break;
            case 8:
                num.getClass();
                uhj.q(m1rVar, rk5Var, p45.i0(1));
                break;
            default:
                int iIntValue7 = num.intValue();
                wce wceVar7 = (wce) rk5Var;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    m1rVar.e(k1r.Small, wceVar7, 6);
                } else {
                    wceVar7.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ cgj(m1r m1rVar, int i, byte b) {
        this.b = b;
        this.c = m1rVar;
    }
}
