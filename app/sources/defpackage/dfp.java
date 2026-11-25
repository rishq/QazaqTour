package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dfp implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ String c;
    public final /* synthetic */ gh5 d;

    public /* synthetic */ dfp(String str, gh5 gh5Var) {
        this.c = str;
        this.d = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        gh5 gh5Var = this.d;
        String str = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    l7l l7lVar = l7l.b;
                    o7l o7lVarF = e78.F(wceVar, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar, iduVarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF, wa1Var4);
                    o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 20.0f, 0.0f, 11);
                    if (str == null) {
                        str = null;
                    }
                    al6.Q(384, wceVar, o7lVarJ0, str);
                    uvh uvhVar = new uvh(1.0f, true);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, uvhVar);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    hza.i(0, gh5Var, wceVar, true);
                    ofj ofjVar = ofj.p;
                    o7l o7lVarJ1 = ut3.J0(l7lVar, 12.0f, 0.0f, 16.0f, 0.0f, 10);
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    ofjVar.o(bx8.k, null, o7lVarJ1, null, null, wceVar, 432, 24);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                shj.e(str, gh5Var, (rk5) obj, p45.i0(55));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ dfp(String str, gh5 gh5Var, int i) {
        this.c = str;
        this.d = gh5Var;
    }
}
