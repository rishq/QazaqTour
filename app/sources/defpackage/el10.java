package defpackage;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class el10 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ rp10 c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ el10(rp10 rp10Var, Function1 function1) {
        this.c = rp10Var;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rp10 rp10Var = this.c;
        switch (b) {
            case 0:
                tfg tfgVar = rp10Var.b;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    bm10 bm10Var = rp10Var.c;
                    boolean zH = wceVar.h(tfgVar) | wceVar.h(bm10Var);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = isg.c0(CollectionsKt.t0(tfgVar, bm10Var));
                        wceVar.R0(objO0);
                    }
                    float f = rp10Var.d.e;
                    o7l o7lVarE = phw.e(u2j.C(l7l.b, "modular_upsell_mini_sheet", wceVar), 1.0f);
                    zfx.b.getClass();
                    szi.t((tfg) objO0, this.d, 0.0f, f, o41.O(ut3.J0(o7lVarE, 0.0f, y29.G, 0.0f, 0.0f, 13)), wceVar, 384);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                szi.d(rp10Var, this.d, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ el10(rp10 rp10Var, Function1 function1, int i) {
        this.c = rp10Var;
        this.d = function1;
    }
}
