package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pcv implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ pcv(o7l o7lVar, Function0 function0) {
        this.b = (byte) 9;
        this.c = o7lVar;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function0 function0 = this.d;
        o7l o7lVar = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                mbj.e(p45.i0(1), (rk5) obj, o7lVar, function0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                mbj.i(p45.i0(1), (rk5) obj, o7lVar, function0);
                break;
            case 2:
                ((Integer) obj2).getClass();
                q2j.u(p45.i0(1), (rk5) obj, o7lVar, function0);
                break;
            case 3:
                ((Integer) obj2).getClass();
                xvy.a(p45.i0(1), (rk5) obj, o7lVar, function0);
                break;
            case 4:
                ((Integer) obj2).getClass();
                shz.g(p45.i0(1), (rk5) obj, o7lVar, function0);
                break;
            case 5:
                ((Integer) obj2).getClass();
                x2j.x(p45.i0(1), (rk5) obj, o7lVar, function0);
                break;
            case 6:
                ((Integer) obj2).getClass();
                r9j.C(p45.i0(1), (rk5) obj, o7lVar, function0);
                break;
            case 7:
                ((Integer) obj2).getClass();
                fz10.d(p45.i0(49), (rk5) obj, o7lVar, function0);
                break;
            case 8:
                ((Integer) obj2).getClass();
                qri.a(p45.i0(49), (rk5) obj, o7lVar, function0);
                break;
            case 9:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarE = phw.e(o7lVar, 1.0f);
                    zfx.b.getClass();
                    float f = y29.G;
                    o7l o7lVarH0 = ut3.H0(ut3.J0(o7lVarE, 0.0f, 0.0f, 0.0f, f, 7), f, 0.0f, 2);
                    float f2 = y29.C;
                    x05 x05VarA = v05.a(new j42(f2, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF, wa1Var4);
                    l7l l7lVar = l7l.b;
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    bx9 bx9Var = biw.a;
                    jy9 jy9Var = jy9.G;
                    jy9Var.F(phw.o(l7lVar, 94.0f, 36.0f), f2, false, wceVar, 6, 4);
                    vlf vlfVar = vlf.j;
                    mx8 mx8Var = mx8.a;
                    vlfVar.r(bx8.D, "Close weather sheet", "Close weather sheet", null, false, a8g.SMALL, null, null, this.d, wceVar, 197040, 216);
                    wceVar.w(true);
                    jy9Var.F(phw.o(l7lVar, 111.0f, 12.0f), 2.0f, false, wceVar, 54, 4);
                    jy9Var.F(phw.o(l7lVar, 61.0f, 12.0f), 2.0f, false, wceVar, 54, 4);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                r2j.y(p45.i0(1), (rk5) obj, o7lVar, function0);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ pcv(o7l o7lVar, Function0 function0, int i) {
        this.b = (byte) 1;
        this.c = o7lVar;
        this.d = function0;
    }

    public /* synthetic */ pcv(Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.d = function0;
        this.c = o7lVar;
    }
}
