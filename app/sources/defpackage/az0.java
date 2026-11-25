package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class az0 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ gh5 d;

    public /* synthetic */ az0(gh5 gh5Var, o7l o7lVar, int i) {
        this.b = (byte) 4;
        this.d = gh5Var;
        this.c = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        gh5 gh5Var = this.d;
        o7l o7lVar = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                si3.f(p45.i0(49), gh5Var, rk5Var, o7lVar);
                break;
            case 1:
                num.getClass();
                j62.e(p45.i0(49), gh5Var, rk5Var, o7lVar);
                break;
            case 2:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarI = hzg.i(o7lVar, pwt.b(8.0f));
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarF0 = ut3.F0(yg8.n(o7lVarI, y09.d.d(wceVar), bb20.k), y29.C);
                    mok mokVarC = rj3.c(jy9.g, false);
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
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    hza.i(0, gh5Var, wceVar, true);
                } else {
                    wceVar.w0();
                }
                break;
            case 3:
                num.getClass();
                u2j.a(p45.i0(55), gh5Var, rk5Var, o7lVar);
                break;
            case 4:
                num.getClass();
                tor.b(p45.i0(7), gh5Var, rk5Var, o7lVar);
                break;
            case 5:
                num.getClass();
                wgj.t(p45.i0(49), gh5Var, rk5Var, o7lVar);
                break;
            default:
                num.getClass();
                baj.b(p45.i0(49), gh5Var, rk5Var, o7lVar);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ az0(o7l o7lVar, gh5 gh5Var) {
        this.b = (byte) 2;
        this.c = o7lVar;
        this.d = gh5Var;
    }

    public /* synthetic */ az0(o7l o7lVar, gh5 gh5Var, int i, byte b) {
        this.b = b;
        this.c = o7lVar;
        this.d = gh5Var;
    }
}
