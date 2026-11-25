package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h0g implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ h0g(int i, int i2, byte b) {
        this.b = b;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                b96 b96Var = (b96) obj3;
                ookVar.getClass();
                znkVar.getClass();
                int iH = b96.h(b96Var.a) + i2 + i;
                jdq jdqVarS = znkVar.S(b96.a(b96Var.a, iH, iH, 0, 0, 12));
                return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 12));
            default:
                ik3 ik3Var = (ik3) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ik3Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).h(ik3Var) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    String strV = uq50.V(i2, i, new Object[]{String.valueOf(i)}, wceVar);
                    bx9 bx9Var = b39.c;
                    ioy ioyVar = ((i39) wceVar.n(bx9Var)).d;
                    ioy ioyVar2 = ((i39) wceVar.n(bx9Var)).c;
                    if (lny.a(f9j.z(wceVar), strV, ioyVar, 3, e96.b(0, u84.O(ik3Var.c(), wceVar), 0, 0, 13), 972).b.f > 2) {
                        ioyVar = ioyVar2;
                    }
                    vlf vlfVar = vlf.u;
                    apy apyVarF = dpy.f(strV);
                    ioyVar.getClass();
                    wceVar.F0(-242476601);
                    riy riyVar = (!ioyVar.equals(((i39) wceVar.n(bx9Var)).d) && ioyVar.equals(((i39) wceVar.n(bx9Var)).c)) ? riy.Size300 : riy.Size400;
                    riy riyVar2 = riyVar;
                    wceVar.w(false);
                    zfx.b.getClass();
                    vlfVar.y(apyVarF, ut3.J0(l7l.b, 0.0f, y29.G, 0.0f, y29.E, 5), null, null, riyVar2, null, null, 0, 3, null, wceVar, 100663296, 0, 748);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
        }
    }
}
