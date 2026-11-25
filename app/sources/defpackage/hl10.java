package defpackage;

import androidx.compose.runtime.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hl10 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ sp10 c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ hl10(sp10 sp10Var, Function1 function1) {
        this.c = sp10Var;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        sp10 sp10Var = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarD = phw.d(l7l.b, 1.0f);
                    mok mokVarC = rj3.c(jy9.j, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarD);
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
                    boolean z = sp10Var instanceof qp10;
                    Function1 function1 = this.d;
                    if (z) {
                        wceVar.F0(1647467952);
                        Object objO0 = wceVar.o0();
                        pk5 pk5Var = qk5.a;
                        if (objO0 == pk5Var) {
                            objO0 = b.d(new fp9(0.0f), vlf.t);
                            wceVar.R0(objO0);
                        }
                        uhl uhlVar = (uhl) objO0;
                        qp10 qp10Var = (qp10) sp10Var;
                        szi.b(qp10Var, ((fp9) uhlVar.getValue()).b, function1, wceVar, 0);
                        cm10 cm10Var = qp10Var.c;
                        np10 np10Var = qp10Var.d;
                        Object objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new kbx(uhlVar, (byte) 14);
                            wceVar.R0(objO1);
                        }
                        szi.r(cm10Var, np10Var, function1, (Function1) objO1, wceVar, 24582);
                        wceVar.w(false);
                    } else {
                        if (!(sp10Var instanceof rp10)) {
                            throw yjx.p(wceVar, -1470878817, false);
                        }
                        wceVar.F0(-1470855054);
                        szi.d((rp10) sp10Var, function1, wceVar, 0);
                        wceVar.w(false);
                    }
                    szi.v(sp10Var.l(), function1, wceVar, 0);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                num.getClass();
                szi.z(sp10Var, this.d, rk5Var, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ hl10(sp10 sp10Var, Function1 function1, int i) {
        this.c = sp10Var;
        this.d = function1;
    }
}
