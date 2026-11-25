package defpackage;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wu1 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;

    public /* synthetic */ wu1(tfg tfgVar) {
        this.b = (byte) 3;
        this.c = tfgVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        tfg tfgVar = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                j62.t(tfgVar, rk5Var, p45.i0(1));
                break;
            case 1:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    nk6.a.i(tfgVar, wceVar, 48);
                } else {
                    wceVar.w0();
                }
                break;
            case 2:
                num.getClass();
                e250.g(tfgVar, rk5Var, p45.i0(1));
                break;
            case 3:
                int iIntValue2 = num.intValue();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    boolean zH = wceVar2.h(tfgVar);
                    Object objO0 = wceVar2.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new wl(tfgVar, (byte) 5);
                        wceVar2.R0(objO0);
                    }
                    cvt.o((Function1) objO0, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            case 4:
                int iIntValue3 = num.intValue();
                wce wceVar3 = (wce) rk5Var;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    aij.c(tfgVar, lsh.National.getId(), ljp.b, wceVar3, 384);
                } else {
                    wceVar3.w0();
                }
                break;
            case 5:
                int iIntValue4 = num.intValue();
                wce wceVar4 = (wce) rk5Var;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    aij.c(tfgVar, lsh.Other.getId(), mjp.b, wceVar4, 384);
                } else {
                    wceVar4.w0();
                }
                break;
            case 6:
                num.getClass();
                z0v.i(tfgVar, rk5Var, p45.i0(1));
                break;
            case 7:
                int iIntValue5 = num.intValue();
                wce wceVar5 = (wce) rk5Var;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    idu iduVarA = hdu.a(al6.b, jy9.l, wceVar5, 0);
                    int iHashCode = Long.hashCode(wceVar5.T);
                    q2q q2qVarP = wceVar5.p();
                    o7l o7lVarF = e78.F(wceVar5, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar5.J0();
                    if (wceVar5.S) {
                        wceVar5.o(vuhVar);
                    } else {
                        wceVar5.U0();
                    }
                    h7z.f(wceVar5, iduVarA, ik5.g);
                    h7z.f(wceVar5, q2qVarP, ik5.f);
                    h7z.b(wceVar5, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar5, ik5.k);
                    h7z.f(wceVar5, o7lVarF, ik5.d);
                    wceVar5.F0(935580831);
                    Iterator it = tfgVar.b.iterator();
                    while (it.hasNext()) {
                        egc.o.a((gng) it.next(), null, null, wceVar5, 3072, 6);
                    }
                    wceVar5.w(false);
                    wceVar5.w(true);
                } else {
                    wceVar5.w0();
                }
                break;
            case 8:
                num.getClass();
                iaj.y(tfgVar, rk5Var, p45.i0(1));
                break;
            case 9:
                num.getClass();
                iaj.u(tfgVar, rk5Var, p45.i0(1));
                break;
            case 10:
                num.getClass();
                scj.c(tfgVar, rk5Var, p45.i0(1));
                break;
            case 11:
                int iIntValue6 = num.intValue();
                wce wceVar6 = (wce) rk5Var;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    Iterator it2 = tfgVar.b.iterator();
                    while (it2.hasNext()) {
                        cqm.e((vpm) it2.next(), wceVar6, 0);
                    }
                } else {
                    wceVar6.w0();
                }
                break;
            case 12:
                num.getClass();
                cqm.d(tfgVar, rk5Var, p45.i0(1));
                break;
            case 13:
                int iIntValue7 = num.intValue();
                wce wceVar7 = (wce) rk5Var;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    int size = tfgVar.b.size() - 1;
                    for (int i = 0; i < size; i++) {
                        mx8 mx8Var = zfx.a;
                        o7l o7lVarE = phw.e(yg8.n(l7lVar, hz8.d.d(wceVar7), bb20.k), 1.0f);
                        zfx.b.getClass();
                        y29 y29Var = y29.a;
                        rj3.a(phw.g(o7lVarE, 1.0f), wceVar7, 0);
                    }
                } else {
                    wceVar7.w0();
                }
                break;
            case 14:
                num.getClass();
                x2j.w(tfgVar, rk5Var, p45.i0(1));
                break;
            case 15:
                num.getClass();
                baj.G(tfgVar, rk5Var, p45.i0(1));
                break;
            case 16:
                num.getClass();
                p2j.x(tfgVar, rk5Var, p45.i0(1));
                break;
            default:
                num.getClass();
                mcj.d(tfgVar, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wu1(tfg tfgVar, byte b) {
        this.b = b;
        this.c = tfgVar;
    }

    public /* synthetic */ wu1(tfg tfgVar, int i, byte b) {
        this.b = b;
        this.c = tfgVar;
    }
}
