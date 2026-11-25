package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k37 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ n37 c;

    public /* synthetic */ k37(n37 n37Var, int i) {
        this.b = (byte) 1;
        this.c = n37Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        n37 n37Var = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7l.b);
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
                    wceVar.F0(1820131164);
                    for (Pair pair : n37Var.b) {
                        syi.m((cpy) pair.b, (cpy) pair.c, null, null, wceVar, 0, 12);
                    }
                    wceVar.w(false);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                num.getClass();
                sao.x(n37Var, rk5Var, p45.i0(1));
                break;
            default:
                int iIntValue2 = num.intValue();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    sao.x(n37Var, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ k37(n37 n37Var, byte b) {
        this.b = b;
        this.c = n37Var;
    }
}
