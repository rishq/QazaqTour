package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w4w implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ w4w(String str, Function0 function0, Function0 function1) {
        this.c = str;
        this.d = function0;
        this.e = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        String str = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarF0 = ut3.F0(l7lVar, 16.0f);
                    x05 x05VarA = v05.a(new j42(16.0f, true, new b31((byte) 25)), jy9.o, wceVar, 6);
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
                    vlf vlfVar = vlf.u;
                    vlfVar.I(new apy("Clear this key?"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                    vlfVar.J(new apy(str), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
                    idu iduVarA = hdu.a(new j42(8.0f, true, new b31((byte) 25)), jy9.l, wceVar, 6);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
                    jy9 jy9Var = jy9.r;
                    if (1.0f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    jy9Var.y(new apy("Cancel"), null, this.d, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                    if (1.0f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    jy9Var.t(new apy("Clear"), null, this.e, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, false, false, null, null, 0, 0, wceVar, 48, 0, 4080);
                    wceVar.w(true);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                waj.e(str, this.d, this.e, (rk5) obj, p45.i0(385));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ w4w(String str, Function0 function0, Function0 function1, int i) {
        this.c = str;
        this.d = function0;
        this.e = function1;
    }
}
