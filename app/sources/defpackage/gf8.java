package defpackage;

import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gf8 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;

    public /* synthetic */ gf8(tfg tfgVar, byte b) {
        this.b = b;
        this.c = tfgVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        tfg tfgVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    o7l o7lVarE = phw.e(l7l.b, 1.0f);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
                    wceVar.F0(-1515404816);
                    Iterator it = tfgVar.b.iterator();
                    while (it.hasNext()) {
                        mri.l((f9v) it.next(), null, wceVar, 0);
                    }
                    wceVar.w(false);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    for (vhh vhhVar : tfgVar.b) {
                        mbj.L(new apy(vhhVar.b), new apy(vhhVar.a), null, wceVar2, 0);
                    }
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                s6w s6wVar = (s6w) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                s6wVar.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? ((wce) rk5Var3).h(s6wVar) : ((wce) rk5Var3).j(s6wVar) ? 4 : 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    wgj.y(s6wVar, tfgVar, null, wceVar3, iIntValue3 & 14);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
