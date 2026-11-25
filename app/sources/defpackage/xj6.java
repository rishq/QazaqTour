package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xj6 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ xj6(tfg tfgVar, boolean z, byte b) {
        this.b = b;
        this.c = tfgVar;
        this.d = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        boolean z = this.d;
        tfg tfgVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    nk6.a.h(tfgVar, z, wceVar, 384);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarE = phw.e(l7l.b, 1.0f);
                    zfx.b.getClass();
                    x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    wceVar2.F0(-1086758945);
                    for (String str : tfgVar.b) {
                        vlf vlfVar = vlf.u;
                        apy apyVarF = dpy.f(str);
                        mx8 mx8Var = zfx.a;
                        vlfVar.I(apyVarF, null, null, z ? d29.d : z19.d, null, 0, 0, null, null, null, wceVar2, 0, 0, 1014);
                    }
                    wceVar2.w(false);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
