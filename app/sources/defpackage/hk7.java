package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hk7 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ hk7(jom jomVar, Function1 function1, boolean z, boolean z2, boolean z3, dpm dpmVar, Function1 function2, npm npmVar, t6m t6mVar) {
        this.g = jomVar;
        this.c = function1;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.h = dpmVar;
        this.i = function2;
        this.j = npmVar;
        this.k = t6mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Object obj5 = this.i;
        Object obj6 = this.h;
        Object obj7 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                nn1.g((w5x) obj7, (yho) obj5, (w5x) obj6, this.c, (Function0) obj4, (lf7) obj3, this.d, this.e, this.f, (rk5) obj, p45.i0(1));
                break;
            default:
                jom jomVar = (jom) obj7;
                final dpm dpmVar = (dpm) obj6;
                final Function1 function1 = (Function1) obj5;
                npm npmVar = (npm) obj4;
                t6m t6mVar = (t6m) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    final boolean z = this.d;
                    final boolean z2 = this.e;
                    final boolean z3 = this.f;
                    final Function1 function2 = this.c;
                    bgm.e(jomVar, function2, szr.K(177336642, wceVar, new y3e() { // from class: mjm
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj8, Object obj9, Object obj10) {
                            ek3 ek3Var = (ek3) obj8;
                            rk5 rk5Var2 = (rk5) obj9;
                            int iIntValue2 = ((Integer) obj10).intValue();
                            ek3Var.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= ((wce) rk5Var2).h(ek3Var) ? 4 : 2;
                            }
                            wce wceVar2 = (wce) rk5Var2;
                            if (!wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                wceVar2.w0();
                            } else if (z && z2 && z3) {
                                wceVar2.F0(226228928);
                                bgm.c(ek3Var, dpmVar, function2, function1, wceVar2, iIntValue2 & 14);
                                wceVar2.w(false);
                            } else {
                                wceVar2.F0(226505696);
                                wceVar2.w(false);
                            }
                            return Unit.a;
                        }
                    }), szr.K(-1560788628, wceVar, new bj(z, npmVar, jomVar, t6mVar)), wceVar, 3456, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ hk7(w5x w5xVar, yho yhoVar, w5x w5xVar2, Function1 function1, Function0 function0, lf7 lf7Var, boolean z, boolean z2, boolean z3, int i) {
        this.g = w5xVar;
        this.i = yhoVar;
        this.h = w5xVar2;
        this.c = function1;
        this.j = function0;
        this.k = lf7Var;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }
}
