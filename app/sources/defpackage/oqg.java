package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class oqg implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ kqg c;

    public /* synthetic */ oqg(kqg kqgVar) {
        this.c = kqgVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        kqg kqgVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zfx.b.getClass();
                    o7l o7lVarH0 = ut3.H0(ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.H, 7), y29.G, 0.0f, 2);
                    idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    e3o.c.k(kqgVar.a, null, null, null, wceVar, 24576, 14);
                    vlf.u.I(new apy(kqgVar.b), null, null, l29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                cb60.o(kqgVar, (rk5) obj, p45.i0(9));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ oqg(kqg kqgVar, int i) {
        this.c = kqgVar;
    }
}
